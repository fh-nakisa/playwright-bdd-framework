package com.framework.hooks;

import com.framework.config.ConfigManager;
import com.framework.utils.BrowserFactory;
import com.framework.utils.ScreenshotUtil;
import io.cucumber.java.*;
import io.qameta.allure.Allure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hooks — Cucumber lifecycle hooks wired to Playwright browser management.
 *
 * <p>Execution order:
 * <ol>
 *   <li>@BeforeAll  — suite-level setup</li>
 *   <li>@Before     — scenario setup (browser init)</li>
 *   <li>@BeforeStep — per-step pre-actions</li>
 *   <li>@AfterStep  — per-step post-actions</li>
 *   <li>@After      — scenario teardown (screenshots, browser close)</li>
 *   <li>@AfterAll   — suite-level teardown</li>
 * </ol>
 * </p>
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public class Hooks {

    private static final Logger log = LoggerFactory.getLogger(Hooks.class);
    private static final ConfigManager config = ConfigManager.INSTANCE;

    // ─────────────────── SUITE HOOKS ─────────────────────────────

    @BeforeAll
    public static void beforeSuite() {
        log.info("╔══════════════════════════════════════════════════╗");
        log.info("║         TEST SUITE STARTED                       ║");
        log.info("║     App     : {}                                 ║", config.appName());
        log.info("║     Base URL: {}                                 ║", config.baseUrl());
        log.info("║     Browser : {}                                 ║", config.browserType());
        log.info("║     Env     : {}                                 ║", config.environment());
        log.info("╚══════════════════════════════════════════════════╝");
    }

    @AfterAll
    public static void afterSuite() {
        log.info("╔══════════════════════════════════════════════════╗");
        log.info("║         TEST SUITE COMPLETED                     ║");
        log.info("╚══════════════════════════════════════════════════╝");
    }

    // ─────────────────── SCENARIO HOOKS ──────────────────────────

    @Before(order = 1)
    public void beforeScenario(Scenario scenario) {
        log.info("──────────────────────────────────────────────────");
        log.info("   SCENARIO START: [{}]", scenario.getName());
        log.info("   Tags: {}", scenario.getSourceTagNames());

        // Add scenario metadata to Allure
        Allure.label("feature", getFeatureName(scenario));
        Allure.label("severity",
                scenario.getSourceTagNames().contains("@critical") ? "critical" : "normal");

        BrowserFactory.initBrowser();
        log.info("   Browser initialised for thread: {}",
                Thread.currentThread().getId());
    }

    @After(order = 1)
    public void afterScenario(Scenario scenario) {
        boolean passed = !scenario.isFailed();

        if (scenario.isFailed() && config.screenshotOnFailure()) {
            log.warn(" SCENARIO FAILED: [{}] — capturing screenshot", scenario.getName());
            captureFailureScreenshot(scenario);
        } else if (!scenario.isFailed() && config.screenshotOnPass()) {
            ScreenshotUtil.captureAndAttach("Pass_" + scenario.getName());
        }

        BrowserFactory.tearDown(scenario.getName(), passed);

        String status = passed ? " PASSED" : " FAILED";
        log.info("   SCENARIO {}: [{}]", status, scenario.getName());
        log.info("──────────────────────────────────────────────────");
    }

    // ─────────────────── TAGGED HOOKS ────────────────────────────

    /** Hook runs only for scenarios tagged with @smoke */
    @Before("@smoke")
    public void beforeSmoke(Scenario scenario) {
        log.info("  [SMOKE] Pre-conditions setup for: {}", scenario.getName());
    }

    /** Hook runs only for scenarios tagged with @regression */
    @Before("@regression")
    public void beforeRegression(Scenario scenario) {
        log.info("  [REGRESSION] Pre-conditions setup for: {}", scenario.getName());
    }

    /** Hook runs only for scenarios tagged with @checkout */
    @Before("@checkout")
    public void beforeCheckout(Scenario scenario) {
        log.info("  [CHECKOUT] Ensuring clean cart state for: {}", scenario.getName());
    }

    // ─────────────────── PRIVATE HELPERS ─────────────────────────

    private void captureFailureScreenshot(Scenario scenario) {
        try {
            byte[] screenshotBytes = BrowserFactory.getPage()
                    .screenshot(new com.microsoft.playwright.Page.ScreenshotOptions()
                            .setFullPage(true));
            ScreenshotUtil.attachToAllure("Failure_" + scenario.getName(), screenshotBytes);
            scenario.attach(screenshotBytes, "image/png",
                    "Screenshot on Failure: " + scenario.getName());
        } catch (Exception e) {
            log.error("Could not capture failure screenshot: {}", e.getMessage());
        }
    }

    private String getFeatureName(Scenario scenario) {
        String id = scenario.getId();
        // Extract feature name from the scenario URI (e.g. features/login.feature)
        if (id.contains("/")) {
            String featureFile = id.substring(id.lastIndexOf('/') + 1);
            return featureFile.replace(".feature", "");
        }
        return "unknown";
    }
}
