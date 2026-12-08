package com.shivam.framework.base;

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

public class DriverFactory {

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public static WebDriver initDriver(String browser, boolean useGrid, String gridUrl) throws MalformedURLException {
        WebDriver driver;
        String targetBrowser = browser.toLowerCase().trim();

        if (useGrid) {
            switch (targetBrowser) {
                case "firefox":
                    driver = new RemoteWebDriver(new URL(gridUrl), new FirefoxOptions());
                    break;
                case "edge":
                    driver = new RemoteWebDriver(new URL(gridUrl), new EdgeOptions());
                    break;
                case "chrome":
                default:
                    driver = new RemoteWebDriver(new URL(gridUrl), new ChromeOptions());
                    break;
            }
        } else {
            switch (targetBrowser) {
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                case "edge":
                    driver = new EdgeDriver();
                    break;
                case "chrome":
                default:
                    driver = new ChromeDriver();
                    break;
            }
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driverThreadLocal.set(driver);
        return getDriver();
    }

    public static WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    public static void quitDriver() {
        if (driverThreadLocal.get() != null) {
            driverThreadLocal.get().quit();
            driverThreadLocal.remove();
        }
    }
}
