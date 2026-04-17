package com.ecommerce.base;

import com.ecommerce.config.ConfigManager;
import com.ecommerce.driver.DriverFactory;
import com.ecommerce.driver.DriverManager;
import io.qameta.allure.Step;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.lang.reflect.Method;

/**
 * Base class for all test classes. Handles per-method driver lifecycle so
 * each test gets a fresh, isolated browser session — required for safe
 * parallel execution (combined with ThreadLocal in DriverManager).
 */
public abstract class BaseTest {

    protected static final Logger log = LogManager.getLogger(BaseTest.class);

    /**
     * Browser resolution order:
     *   1. -Dbrowser=... from Maven/CLI (highest priority)
     *   2. <parameter name="browser"> from testng.xml
     *   3. config.properties fallback
     */
    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser"})
    public void setUp(@Optional String xmlBrowser, Method method, ITestContext context) {
        String browser = System.getProperty("browser",
                xmlBrowser != null ? xmlBrowser : ConfigManager.get().browser());

        log.info("═══════════════════════════════════════════════════════════");
        log.info("Test: {} | Browser: {} | Thread: {}",
                method.getName(), browser, Thread.currentThread().getId());
        log.info("═══════════════════════════════════════════════════════════");

        DriverFactory.createDriver(browser);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.removeDriver();
    }

    @Step("Navigate to: {url}")
    protected void navigateTo(String url) {
        DriverManager.getDriver().get(url);
    }
}
