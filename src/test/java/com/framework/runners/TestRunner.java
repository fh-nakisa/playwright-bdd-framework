package com.framework.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * TestRunner — Entry point for the Cucumber-TestNG test suite.
 *
 * <p>Configures:
 * <ul>
 *   <li>Feature file location</li>
 *   <li>Step definition package glue</li>
 *   <li>Active plugins (Allure, HTML, JSON, Pretty)</li>
 *   <li>Parallel execution via TestNG DataProvider</li>
 *   <li>Tag filtering at runtime (-Dcucumber.filter.tags="@smoke")</li>
 * </ul>
 * </p>
 *
 * <b>Run examples:</b>
 * <pre>
 *   mvn test                                          # All tests
 *   mvn test -Dcucumber.filter.tags="@smoke"          # Smoke suite
 *   mvn test -Dcucumber.filter.tags="@regression"     # Regression suite
 *   mvn test -Dcucumber.filter.tags="@login"          # Login tests only
 *   mvn test -Dbrowser.type=firefox                   # Firefox
 *   mvn test -Dbrowser.headless=false                 # Headed mode
 * </pre>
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
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "junit:target/cucumber-reports/cucumber.xml",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
                "com.framework.listeners.CucumberReportPlugin"
        },
        monochrome = true,
        publish    = false,
        tags       = "not @wip"
)
public class TestRunner extends AbstractTestNGCucumberTests {

    /**
     * Enables parallel scenario execution.
     * Thread count is controlled via testng.xml &lt;suite parallel="methods" thread-count="N"/&gt;
     */
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
