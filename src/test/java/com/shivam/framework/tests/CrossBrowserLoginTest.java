package com.shivam.framework.tests;

import com.shivam.framework.base.DriverFactory;
import com.shivam.framework.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.net.MalformedURLException;

public class CrossBrowserLoginTest {

    private LoginPage loginPage;
    private static final String BASE_URL = "https://practicetestautomation.com/practice-test-login/";


    @Parameters({"browser"})
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser) throws MalformedURLException {
        WebDriver driver = DriverFactory.initDriver(browser, false, "http://localhost:4444/wd/hub");
        loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
    }

    @Test(priority = 1, description = "Verify login page UI elements render across browsers")
    public void verifyLoginUIElements() {
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login submit button should be visible.");
    }

    @Test(priority = 2, description = "Verify valid credentials redirect to secure area")
    public void verifyValidLogin() {
        loginPage.login("tomsmith", "SuperSecretPassword!");
        String status = loginPage.getStatusMessage();
        Assert.assertTrue(status.contains("You logged into a secure area!"), "Unexpected login status: " + status);
    }

    @Test(priority = 3, description = "Verify invalid credentials display proper validation error")
    public void verifyInvalidLogin() {
        loginPage.login("invalidUser", "wrongPassword");
        String status = loginPage.getStatusMessage();
        Assert.assertTrue(status.contains("Your username is invalid!"), "Expected invalid user error message.");
    }

    @AfterMethod
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
