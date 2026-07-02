package com.framework.listeners;

import com.framework.config.ConfigManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * RetryAnalyzer — Automatically retries flaky tests up to a configurable limit.
 *
 * <p>Configure max retries via {@code retry.count} in config.properties.</p>
 *
 * @author  Farhan Hameed
 * @version 1.0.0
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    private static final Logger log = LoggerFactory.getLogger(RetryAnalyzer.class);
    private static final int MAX_RETRY = ConfigManager.INSTANCE.retryCount();

    private final java.util.concurrent.atomic.AtomicInteger retryCount
            = new java.util.concurrent.atomic.AtomicInteger(0);

    @Override
    public boolean retry(ITestResult result) {
        if (retryCount.get() < MAX_RETRY) {
            int attempt = retryCount.incrementAndGet();
            log.warn(" Retrying test [{}] — Attempt {}/{}",
                    result.getName(), attempt, MAX_RETRY);
            return true;
        }
        log.error(" Test [{}] failed after {} retries", result.getName(), MAX_RETRY);
        return false;
    }
}
