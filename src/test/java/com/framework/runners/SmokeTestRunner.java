package com.framework.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * SmokeTestRunner — Runs only scenarios tagged with {@code @smoke}.
 *
 * <p>Usage: {@code mvn test -Dsurefire.suiteXmlFiles=src/test/resources/config/smoke-testng.xml}</p>
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
@CucumberOptions(
        features  = "src/test/resources/features",
        glue      = {
                "com.framework.stepdefinitions",
                "com.framework.hooks"
        },
        plugin    = {
                "pretty",
                "html:target/cucumber-reports/smoke-report.html",
                "json:target/cucumber-reports/smoke.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
        },
        tags      = "@smoke",
        monochrome = true
)
public class SmokeTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
