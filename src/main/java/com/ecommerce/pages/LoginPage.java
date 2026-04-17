package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.config.ConfigManager;
import com.ecommerce.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By usernameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");
    private final By loginLogo = By.className("login_logo");

    @Step("Open login page")
    public LoginPage open() {
        driver.get(ConfigManager.get().baseUrl());
        WaitUtils.waitForVisible(loginLogo);
        log.info("Login page opened: {}", driver.getCurrentUrl());
        return this;
    }

    @Step("Enter username: {username}")
    public LoginPage enterUsername(String username) {
        type(usernameField, username);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        type(passwordField, password);
        return this;
    }

    @Step("Click login button")
    public ProductsPage clickLogin() {
        click(loginButton);
        return new ProductsPage();
    }

    @Step("Click login button (expecting failure)")
    public LoginPage clickLoginExpectingFailure() {
        click(loginButton);
        return this;
    }

    @Step("Perform login with user: {username}")
    public ProductsPage loginAs(String username, String password) {
        return enterUsername(username).enterPassword(password).clickLogin();
    }

    @Step("Attempt login expecting failure")
    public LoginPage attemptLogin(String username, String password) {
        return enterUsername(username).enterPassword(password).clickLoginExpectingFailure();
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }
}
