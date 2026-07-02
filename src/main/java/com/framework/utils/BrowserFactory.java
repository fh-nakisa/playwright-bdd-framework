package com.framework.utils;

import com.framework.config.ConfigManager;
import com.microsoft.playwright.*;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Tracing.StartOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Paths;
import java.util.Arrays;

/**
 * BrowserFactory — Thread-safe Playwright browser/context/page lifecycle management.
 *
 * <p>Uses ThreadLocal to support parallel test execution. Each thread gets its own
 * Playwright instance, Browser, BrowserContext, and Page.</p>
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public class BrowserFactory {

    private static final Logger log = LoggerFactory.getLogger(BrowserFactory.class);
    private static final ConfigManager config = ConfigManager.INSTANCE;

    private static final ThreadLocal<Playwright> playwrightThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<Browser>   browserThreadLocal     = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> contextThreadLocal = new ThreadLocal<>();
    private static final ThreadLocal<Page>       pageThreadLocal        = new ThreadLocal<>();

    private BrowserFactory() {}

    // ─────────────────────────── INIT ────────────────────────────

    /**
     * Initialises Playwright, launches the configured browser, creates context + page.
     */
    public static void initBrowser() {
        log.info("Initialising Playwright | Browser: {} | Headless: {}",
                config.browserType(), config.headless());

        Playwright playwright = Playwright.create();
        playwrightThreadLocal.set(playwright);

        Browser browser = launchBrowser(playwright);
        browserThreadLocal.set(browser);

        BrowserContext context = createContext(browser);
        contextThreadLocal.set(context);

        if (config.traceEnabled()) {
            context.tracing().start(new StartOptions()
                    .setScreenshots(true)
                    .setSnapshots(true)
                    .setSources(true));
            log.info("Playwright trace recording started");
        }

        Page page = context.newPage();
        page.setDefaultTimeout(config.timeout());
        page.setDefaultNavigationTimeout(config.timeout());
        pageThreadLocal.set(page);

        log.info("  Browser initialised successfully");
    }

    private static Browser launchBrowser(Playwright playwright) {
        LaunchOptions options = new LaunchOptions()
                .setHeadless(config.headless())
                .setSlowMo(config.slowMo())
                .setArgs(Arrays.asList(
                        "--no-sandbox",
                        "--disable-dev-shm-usage",
                        "--disable-gpu",
                        "--disable-extensions"
                ));

        return switch (config.browserType().toLowerCase()) {
            case "firefox"  -> playwright.firefox().launch(options);
            case "webkit"   -> playwright.webkit().launch(options);
            default         -> playwright.chromium().launch(options);
        };
    }

    private static BrowserContext createContext(Browser browser) {
        Browser.NewContextOptions contextOptions = new Browser.NewContextOptions()
                .setViewportSize(config.viewportWidth(), config.viewportHeight())
                .setIgnoreHTTPSErrors(true)
                .setAcceptDownloads(true)
                .setLocale("en-US");

        if (config.recordVideo()) {
            contextOptions.setRecordVideoDir(Paths.get("reports/videos/"));
            log.info("📹 Video recording enabled");
        }

        return browser.newContext(contextOptions);
    }

    // ─────────────────────────── GETTERS ─────────────────────────

    public static Page getPage() {
        Page page = pageThreadLocal.get();
        if (page == null) {
            throw new IllegalStateException("Page not initialised. Call initBrowser() first.");
        }
        return page;
    }

    public static BrowserContext getContext() {
        return contextThreadLocal.get();
    }

    public static Browser getBrowser() {
        return browserThreadLocal.get();
    }

    // ─────────────────────────── TEARDOWN ────────────────────────

    /**
     * Saves trace (if enabled) and cleanly closes all Playwright resources.
     *
     * @param scenarioName used as the trace filename
     * @param passed       whether the scenario passed (controls trace saving)
     */
    public static void tearDown(String scenarioName, boolean passed) {
        try {
            if (config.traceEnabled()) {
                String safeName = scenarioName.replaceAll("[^a-zA-Z0-9_\\-]", "_");
                String tracePath = "reports/traces/" + safeName + ".zip";
                getContext().tracing().stop(
                        new Tracing.StopOptions().setPath(Paths.get(tracePath)));
                log.info("   Trace saved → {}", tracePath);
            }
        } catch (Exception e) {
            log.warn("Could not save trace: {}", e.getMessage());
        } finally {
            closeSafely(pageThreadLocal.get(),    "Page");
            closeSafely(contextThreadLocal.get(), "BrowserContext");
            closeSafely(browserThreadLocal.get(), "Browser");
            closeSafely(playwrightThreadLocal.get(), "Playwright");

            pageThreadLocal.remove();
            contextThreadLocal.remove();
            browserThreadLocal.remove();
            playwrightThreadLocal.remove();

            log.info("  Browser resources cleaned up");
        }
    }

    private static void closeSafely(AutoCloseable resource, String name) {
        if (resource != null) {
            try {
                resource.close();
                log.debug("Closed {}", name);
            } catch (Exception e) {
                log.warn("Error closing {}: {}", name, e.getMessage());
            }
        }
    }
}
