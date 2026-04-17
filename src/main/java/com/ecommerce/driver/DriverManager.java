package com.ecommerce.driver;

import org.openqa.selenium.WebDriver;

/**
 * ThreadLocal WebDriver storage — critical for parallel execution safety.
 * Each TestNG thread gets its own WebDriver instance, preventing cross-thread contamination.
 */
public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException(
                    "WebDriver has not been initialized for this thread. " +
                    "Call DriverFactory.createDriver() first.");
        }
        return driver;
    }

    public static void setDriver(WebDriver driver) {
        DRIVER.set(driver);
    }

    public static void removeDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception ignored) {
                // swallow — driver may already be dead
            }
            DRIVER.remove();
        }
    }
}
