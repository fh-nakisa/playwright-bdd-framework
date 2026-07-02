package com.framework.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.LoadPolicy;
import org.aeonbits.owner.Config.LoadType;
import org.aeonbits.owner.Config.Sources;
import org.aeonbits.owner.ConfigFactory;

/**
 * Centralized Configuration Manager
 * Loads properties from config.properties with system property override support.
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
@LoadPolicy(LoadType.MERGE)
@Sources({
        "system:properties",
        "system:env",
        "classpath:config/config.properties"
})
public interface ConfigManager extends Config {

    // =================== SINGLETON INSTANCE ===================
    ConfigManager INSTANCE = ConfigFactory.create(ConfigManager.class, System.getProperties(), System.getenv());

    // =================== APPLICATION ===================
    @Key("app.base.url")
    @DefaultValue("https://www.saucedemo.com")
    String baseUrl();

    @Key("app.name")
    @DefaultValue("SauceDemo")
    String appName();

    // =================== BROWSER SETTINGS ===================
    @Key("browser.type")
    @DefaultValue("chromium")
    String browserType();

    @Key("browser.headless")
    @DefaultValue("true")
    boolean headless();

    @Key("browser.slowmo")
    @DefaultValue("0")
    int slowMo();

    @Key("browser.timeout")
    @DefaultValue("30000")
    int timeout();

    @Key("browser.viewport.width")
    @DefaultValue("1920")
    int viewportWidth();

    @Key("browser.viewport.height")
    @DefaultValue("1080")
    int viewportHeight();

    @Key("browser.record.video")
    @DefaultValue("false")
    boolean recordVideo();

    @Key("browser.trace.enabled")
    @DefaultValue("false")
    boolean traceEnabled();

    // =================== CREDENTIALS ===================
    @Key("credentials.standard.user")
    @DefaultValue("standard_user")
    String standardUser();

    @Key("credentials.standard.password")
    @DefaultValue("secret_sauce")
    String standardPassword();

    @Key("credentials.locked.user")
    @DefaultValue("locked_out_user")
    String lockedUser();

    @Key("credentials.performance.user")
    @DefaultValue("performance_glitch_user")
    String performanceUser();

    // =================== RETRY & TIMEOUT ===================
    @Key("retry.count")
    @DefaultValue("2")
    int retryCount();

    @Key("explicit.wait")
    @DefaultValue("10000")
    int explicitWait();

    // =================== REPORTING ===================
    @Key("screenshot.on.failure")
    @DefaultValue("true")
    boolean screenshotOnFailure();

    @Key("screenshot.on.pass")
    @DefaultValue("false")
    boolean screenshotOnPass();

    @Key("reports.dir")
    @DefaultValue("reports")
    String reportsDir();

    // =================== ENVIRONMENT ===================
    @Key("environment")
    @DefaultValue("staging")
    String environment();

    @Key("parallel.threads")
    @DefaultValue("2")
    int parallelThreads();
}
