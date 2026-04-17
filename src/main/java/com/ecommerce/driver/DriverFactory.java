package com.ecommerce.driver;

import com.ecommerce.config.ConfigManager;
import com.ecommerce.config.FrameworkConfig;
import com.ecommerce.enums.BrowserType;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class DriverFactory {

    private static final Logger log = LogManager.getLogger(DriverFactory.class);
    private static final FrameworkConfig CONFIG = ConfigManager.get();

    private DriverFactory() {
    }

    public static WebDriver createDriver(String browserName) {
        BrowserType browser = BrowserType.fromString(browserName);
        log.info("Creating WebDriver for browser: {}", browser);

        WebDriver driver = CONFIG.remoteExecution()
                ? createRemoteDriver(browser)
                : createLocalDriver(browser);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(CONFIG.implicitWait()));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(CONFIG.pageLoadTimeout()));

        DriverManager.setDriver(driver);
        return driver;
    }

    private static WebDriver createLocalDriver(BrowserType browser) {
        return switch (browser) {
            case CHROME -> {
                WebDriverManager.chromedriver().setup();
                yield new ChromeDriver(buildChromeOptions());
            }
            case EDGE -> {
                WebDriverManager.edgedriver().setup();
                yield new EdgeDriver(buildEdgeOptions());
            }
            case FIREFOX -> {
                WebDriverManager.firefoxdriver().setup();
                yield new FirefoxDriver(buildFirefoxOptions());
            }
        };
    }

    private static WebDriver createRemoteDriver(BrowserType browser) {
        try {
            MutableCapabilities options = switch (browser) {
                case CHROME -> buildChromeOptions();
                case EDGE -> buildEdgeOptions();
                case FIREFOX -> buildFirefoxOptions();
            };
            return new RemoteWebDriver(new URL(CONFIG.gridUrl()), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException("Invalid Selenium Grid URL: " + CONFIG.gridUrl(), e);
        }
    }

    private static ChromeOptions buildChromeOptions() {
        ChromeOptions options = new ChromeOptions();
        if (CONFIG.headless()) {
            options.addArguments("--headless=new");
        }
        options.addArguments(
                "--disable-gpu",
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--remote-allow-origins=*",
                "--disable-notifications",
                "--window-size=1920,1080"
        );
        return options;
    }

    private static EdgeOptions buildEdgeOptions() {
        EdgeOptions options = new EdgeOptions();
        if (CONFIG.headless()) {
            options.addArguments("--headless=new");
        }
        options.addArguments(
                "--disable-gpu",
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-notifications",
                "--window-size=1920,1080"
        );
        return options;
    }

    private static FirefoxOptions buildFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        if (CONFIG.headless()) {
            options.addArguments("-headless");
        }
        return options;
    }
}
