package com.framework.utils;

import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * ScreenshotUtil — Captures and attaches screenshots to Allure reports.
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public class ScreenshotUtil {

    private static final Logger log = LoggerFactory.getLogger(ScreenshotUtil.class);
    private static final String SCREENSHOT_DIR = "reports/screenshots";

    private ScreenshotUtil() {}

    /**
     * Captures a full-page screenshot and attaches it to the Allure report.
     *
     * @param name a descriptive label for the screenshot
     */
    public static void captureAndAttach(String name) {
        try {
            Page page = BrowserFactory.getPage();
            byte[] screenshot = page.screenshot(
                    new Page.ScreenshotOptions().setFullPage(true));

            // Attach inline to Allure report
            Allure.addAttachment(name, "image/png",
                    new ByteArrayInputStream(screenshot), ".png");

            // Also save to disk
            saveToFile(name, screenshot);

        } catch (Exception e) {
            log.error(" Failed to capture screenshot '{}': {}", name, e.getMessage());
        }
    }

    /**
     * Attaches an already-captured byte[] screenshot to Allure.
     */
    public static void attachToAllure(String name, byte[] screenshotBytes) {
        try {
            Allure.addAttachment(name, "image/png",
                    new ByteArrayInputStream(screenshotBytes), ".png");
        } catch (Exception e) {
            log.warn("Could not attach screenshot to Allure: {}", e.getMessage());
        }
    }

    /**
     * Saves screenshot bytes to disk under reports/screenshots/.
     */
    private static void saveToFile(String name, byte[] bytes) {
        try {
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String safeName  = name.replaceAll("[^a-zA-Z0-9_\\-]", "_");
            Path dir         = Paths.get(SCREENSHOT_DIR);
            Files.createDirectories(dir);
            Path file = dir.resolve(safeName + "_" + timestamp + ".png");
            Files.write(file, bytes);
            log.debug("  Screenshot saved → {}", file);
        } catch (Exception e) {
            log.warn("Could not save screenshot to disk: {}", e.getMessage());
        }
    }
}
