package com.framework.listeners;

import io.cucumber.plugin.EventListener;
import io.cucumber.plugin.event.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * CucumberReportPlugin — Custom Cucumber EventListener for console summary reporting.
 *
 * <p>Tracks scenario pass/fail counts and prints a summary banner at the end of the run.</p>
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public class CucumberReportPlugin implements EventListener {

    private static final Logger log = LoggerFactory.getLogger(CucumberReportPlugin.class);

    private final AtomicInteger passed  = new AtomicInteger(0);
    private final AtomicInteger failed  = new AtomicInteger(0);
    private final AtomicInteger skipped = new AtomicInteger(0);
    private long suiteStartTime;

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestRunStarted.class,  this::onTestRunStarted);
        publisher.registerHandlerFor(TestCaseStarted.class, this::onTestCaseStarted);
        publisher.registerHandlerFor(TestCaseFinished.class,this::onTestCaseFinished);
        publisher.registerHandlerFor(TestRunFinished.class, this::onTestRunFinished);
        publisher.registerHandlerFor(TestStepFinished.class,this::onStepFinished);
    }

    private void onTestRunStarted(TestRunStarted event) {
        suiteStartTime = System.currentTimeMillis();
        log.info("  Test Run Started at {}", java.time.LocalDateTime.now());
    }

    private void onTestCaseStarted(TestCaseStarted event) {
        log.debug("  Scenario: {}", event.getTestCase().getName());
    }

    private void onTestCaseFinished(TestCaseFinished event) {
        Status status = event.getResult().getStatus();
        String scenarioName = event.getTestCase().getName();
        switch (status) {
            case PASSED  -> { passed.incrementAndGet();  log.info(" PASSED  : {}", scenarioName); }
            case FAILED  -> { failed.incrementAndGet();  log.error(" FAILED  : {}", scenarioName); }
            case SKIPPED -> { skipped.incrementAndGet(); log.warn(" SKIPPED : {}", scenarioName); }
            default      -> log.debug(" {} : {}", status, scenarioName);
        }
    }

    private void onStepFinished(TestStepFinished event) {
        if (event.getResult().getStatus() == Status.FAILED) {
            Throwable error = event.getResult().getError();
            if (error != null) {
                log.error("   Step failure: {}", error.getMessage());
            }
        }
    }

    private void onTestRunFinished(TestRunFinished event) {
        long duration = (System.currentTimeMillis() - suiteStartTime) / 1000;
        int  total    = passed.get() + failed.get() + skipped.get();

        log.info("");
        log.info("╔══════════════════════════════════════════════════════╗");
        log.info("║              TEST EXECUTION SUMMARY                  ║");
        log.info("╠══════════════════════════════════════════════════════╣");
        log.info("║  Total Scenarios : {:>4}                             ║", total);
        log.info("║  Passed       : {:>4}                                ║", passed.get());
        log.info("║  Failed       : {:>4}                                ║", failed.get());
        log.info("║  Skipped      : {:>4}                                ║", skipped.get());
        log.info("║  Duration     : {}s                                  ║", duration);
        log.info("╚══════════════════════════════════════════════════════╝");
        log.info("");

        if (failed.get() > 0) {
            log.error("  {} scenario(s) FAILED. Check Allure report for details.", failed.get());
        } else {
            log.info(" All scenarios passed!");
        }
    }
}
