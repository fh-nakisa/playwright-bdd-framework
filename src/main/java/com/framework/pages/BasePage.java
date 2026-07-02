package com.framework.pages;

import com.framework.config.ConfigManager;
import com.framework.utils.BrowserFactory;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * BasePage — Foundation class for all Page Objects.
 *
 * <p>Wraps Playwright's {@link Page} API with:
 * <ul>
 *   <li>Fluent, expressive action methods</li>
 *   <li>Built-in Allure step annotations</li>
 *   <li>Structured logging on every interaction</li>
 *   <li>Smart waits and error-safe operations</li>
 * </ul></p>
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public abstract class BasePage {

    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected final Page page;
    protected final ConfigManager config = ConfigManager.INSTANCE;

    protected BasePage() {
        this.page = BrowserFactory.getPage();
    }

    // ─────────────────────── NAVIGATION ──────────────────────────

    @Step("Navigate to: {url}")
    public void navigateTo(String url) {
        log.info("Navigating to: {}", url);
        page.navigate(url);
        waitForPageLoad();
    }

    public void navigateToBaseUrl() {
        navigateTo(config.baseUrl());
    }

    @Step("Go back in browser history")
    public void goBack() {
        page.goBack();
        waitForPageLoad();
    }

    @Step("Refresh page")
    public void refresh() {
        page.reload();
        waitForPageLoad();
    }

    public void waitForPageLoad() {
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    // ─────────────────────── INTERACTIONS ────────────────────────

    @Step("Click on element: {selector}")
    public void click(String selector) {
        log.debug("   Click → {}", selector);
        waitForVisible(selector);
        page.click(selector);
    }

    @Step("Click on locator")
    public void click(Locator locator) {
        log.debug("   Click → {}", locator);
        locator.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE));
        locator.click();
    }

    @Step("Fill '{value}' into: {selector}")
    public void fill(String selector, String value) {
        log.debug("   Fill '{}' → {}", value, selector);
        waitForVisible(selector);
        page.fill(selector, value);
    }

    @Step("Clear and type '{value}' into: {selector}")
    public void clearAndType(String selector, String value) {
        log.debug("   ClearAndType '{}' → {}", value, selector);
        waitForVisible(selector);
        page.locator(selector).clear();
        page.locator(selector).fill(value);
    }

    @Step("Select option '{value}' in dropdown: {selector}")
    public void selectDropdownByValue(String selector, String value) {
        log.debug(" SelectDropdown '{}' → {}", value, selector);
        waitForVisible(selector);
        page.selectOption(selector, value);
    }

    @Step("Select option by label '{label}' in dropdown: {selector}")
    public void selectDropdownByLabel(String selector, String label) {
        log.debug(" SelectDropdownByLabel '{}' → {}", label, selector);
        waitForVisible(selector);
        page.selectOption(selector, new com.microsoft.playwright.options.SelectOption().setLabel(label));
    }

    @Step("Check checkbox: {selector}")
    public void check(String selector) {
        waitForVisible(selector);
        page.check(selector);
    }

    @Step("Hover over: {selector}")
    public void hover(String selector) {
        waitForVisible(selector);
        page.hover(selector);
    }

    @Step("Double-click on: {selector}")
    public void doubleClick(String selector) {
        waitForVisible(selector);
        page.dblclick(selector);
    }

    @Step("Press key '{key}' on: {selector}")
    public void pressKey(String selector, String key) {
        page.press(selector, key);
    }

    @Step("Scroll element into view: {selector}")
    public void scrollIntoView(String selector) {
        page.locator(selector).scrollIntoViewIfNeeded();
    }

    // ─────────────────────── ASSERTIONS / READS ──────────────────

    public String getText(String selector) {
        waitForVisible(selector);
        return page.textContent(selector);
    }

    public String getText(Locator locator) {
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        return locator.textContent();
    }

    public String getInputValue(String selector) {
        waitForVisible(selector);
        return page.inputValue(selector);
    }

    public String getAttribute(String selector, String attribute) {
        waitForVisible(selector);
        return page.getAttribute(selector, attribute);
    }

    public String getCurrentUrl() {
        return page.url();
    }

    public String getPageTitle() {
        return page.title();
    }

    // ─────────────────────── VISIBILITY ──────────────────────────

    public boolean isVisible(String selector) {
        try {
            return page.locator(selector).isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEnabled(String selector) {
        waitForVisible(selector);
        return page.locator(selector).isEnabled();
    }

    public boolean isChecked(String selector) {
        return page.locator(selector).isChecked();
    }

    public int countElements(String selector) {
        return page.locator(selector).count();
    }

    // ─────────────────────── WAITS ───────────────────────────────

    public void waitForVisible(String selector) {
        page.locator(selector).waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(config.timeout()));
    }

    public void waitForHidden(String selector) {
        page.locator(selector).waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.HIDDEN)
                .setTimeout(config.timeout()));
    }

    public void waitForText(String selector, String text) {
        page.waitForSelector(selector + ":has-text(\"" + text + "\")");
    }

    public void waitForUrl(String urlPattern) {
        page.waitForURL("**" + urlPattern + "**");
    }

    public void waitForMillis(int ms) {
        page.waitForTimeout(ms);
    }

    // ─────────────────────── SCREENSHOT ──────────────────────────

    @Step("Take screenshot: {name}")
    public byte[] takeScreenshot(String name) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String filename  = "screenshots/" + name + "_" + timestamp + ".png";
        byte[] bytes     = page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get(filename))
                .setFullPage(true));
        log.info("  Screenshot saved → {}", filename);
        return bytes;
    }

    public byte[] takeScreenshotBytes() {
        return page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
    }

    // ─────────────────────── ALERTS / DIALOGS ────────────────────

    @Step("Accept browser dialog")
    public void acceptDialog() {
        page.onDialog(dialog -> {
            log.info("Dialog accepted: {}", dialog.message());
            dialog.accept();
        });
    }

    @Step("Dismiss browser dialog")
    public void dismissDialog() {
        page.onDialog(dialog -> {
            log.info("Dialog dismissed: {}", dialog.message());
            dialog.dismiss();
        });
    }

    // ─────────────────────── FRAMES ──────────────────────────────

    public Locator getFrameLocator(String frameSelector, String elementSelector) {
        return page.frameLocator(frameSelector).locator(elementSelector);
    }
}
