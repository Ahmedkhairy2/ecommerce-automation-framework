package com.ecommerce.listeners;

import com.ecommerce.driver.DriverManager;
import com.ecommerce.utils.ScreenshotUtils;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

/**
 * TestNG listener that:
 *   - Logs start/pass/fail/skip events
 *   - Captures screenshots on failure (file + Allure attachment)
 *   - Attaches page source on failure for debugging
 */
public class TestListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        log.info("▶ STARTING: {}.{}",
                result.getTestClass().getRealClass().getSimpleName(),
                result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("✔ PASSED: {} ({}ms)",
                result.getMethod().getMethodName(),
                result.getEndMillis() - result.getStartMillis());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        log.error("✘ FAILED: {} — {}", testName,
                result.getThrowable() == null ? "" : result.getThrowable().getMessage());

        try {
            WebDriver driver = DriverManager.getDriver();
            if (driver == null) return;

            // File-based screenshot
            ScreenshotUtils.captureScreenshot(testName);

            // Allure attachments
            byte[] png = ScreenshotUtils.captureScreenshotAsBytes();
            if (png.length > 0) {
                Allure.addAttachment("Screenshot on Failure", "image/png",
                        new ByteArrayInputStream(png), "png");
            }
            Allure.addAttachment("Page Source", "text/html", driver.getPageSource(), "html");
            Allure.addAttachment("URL", "text/plain", driver.getCurrentUrl());
        } catch (Exception e) {
            log.error("Failed to capture failure artifacts: {}", e.getMessage());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log.warn("⊘ SKIPPED: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("Suite '{}' — Passed: {}, Failed: {}, Skipped: {}",
                context.getName(),
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
    }
}
