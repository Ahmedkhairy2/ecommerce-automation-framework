package com.ecommerce.listeners;

import com.ecommerce.config.ConfigManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Re-runs failed tests up to configured retry.count.
 * Applied globally via {@link RetryListener} (IAnnotationTransformer).
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    private static final Logger log = LogManager.getLogger(RetryAnalyzer.class);
    private static final int MAX_RETRIES = ConfigManager.get().retryCount();

    private int attempt = 0;

    @Override
    public boolean retry(ITestResult result) {
        if (attempt < MAX_RETRIES) {
            attempt++;
            log.warn("Retrying test '{}' — attempt {}/{}",
                    result.getName(), attempt, MAX_RETRIES);
            return true;
        }
        log.error("Test '{}' failed after {} retries", result.getName(), MAX_RETRIES);
        return false;
    }
}
