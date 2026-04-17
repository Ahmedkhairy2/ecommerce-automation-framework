package com.ecommerce.utils;

import com.ecommerce.config.ConfigManager;
import com.ecommerce.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Centralized explicit-wait utility. All page objects should use these methods
 * instead of calling WebDriverWait directly — keeps timeout logic consistent.
 */
public final class WaitUtils {

    private static final int DEFAULT_TIMEOUT = ConfigManager.get().explicitWait();

    private WaitUtils() {
    }

    private static WebDriverWait wait(int seconds) {
        return new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(seconds));
    }

    public static WebElement waitForVisible(By locator) {
        return waitForVisible(locator, DEFAULT_TIMEOUT);
    }

    public static WebElement waitForVisible(By locator, int seconds) {
        return wait(seconds).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(By locator) {
        return waitForClickable(locator, DEFAULT_TIMEOUT);
    }

    public static WebElement waitForClickable(By locator, int seconds) {
        return wait(seconds).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static WebElement waitForPresent(By locator) {
        return wait(DEFAULT_TIMEOUT).until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public static List<WebElement> waitForAllVisible(By locator) {
        return wait(DEFAULT_TIMEOUT)
                .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    public static boolean waitForInvisible(By locator) {
        return wait(DEFAULT_TIMEOUT).until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static boolean waitForUrlContains(String fragment) {
        return wait(DEFAULT_TIMEOUT).until(ExpectedConditions.urlContains(fragment));
    }

    public static boolean waitForTitleContains(String fragment) {
        return wait(DEFAULT_TIMEOUT).until(ExpectedConditions.titleContains(fragment));
    }

    public static <T> T waitFor(ExpectedCondition<T> condition) {
        return wait(DEFAULT_TIMEOUT).until(condition);
    }

    public static void waitForPageLoad() {
        wait(DEFAULT_TIMEOUT).until((WebDriver d) ->
                ((org.openqa.selenium.JavascriptExecutor) d)
                        .executeScript("return document.readyState").equals("complete"));
    }
}
