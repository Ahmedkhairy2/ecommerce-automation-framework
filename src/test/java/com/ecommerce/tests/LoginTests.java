package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.config.ConfigManager;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductsPage;
import com.ecommerce.utils.TestDataProvider;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Authentication")
@Feature("Login")
public class LoginTests extends BaseTest {

    @Test(description = "Valid user can log in successfully", groups = {"smoke", "regression"})
    @Severity(SeverityLevel.BLOCKER)
    @Story("Valid login")
    @Description("Verify that a standard user can log in with valid credentials and reach the products page.")
    public void verifyValidLogin() {
        ProductsPage products = new LoginPage()
                .open()
                .loginAs(ConfigManager.get().standardUsername(), ConfigManager.get().password());

        Assert.assertTrue(products.isLoaded(), "Products page should be loaded after valid login");
        Assert.assertEquals(products.getTitleText(), "Products",
                "Products page title mismatch");
    }

    @Test(description = "Invalid credentials show appropriate error",
            dataProvider = "invalidCredentials", dataProviderClass = TestDataProvider.class,
            groups = {"regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Story("Invalid login")
    @Description("Verify login fails with expected error message for various invalid credentials.")
    public void verifyInvalidLogin(String username, String password, String expectedError) {
        LoginPage loginPage = new LoginPage().open().attemptLogin(username, password);

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message should be displayed");
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError,
                "Error message did not match expected");
    }

    @Test(description = "User can log out successfully", groups = {"regression"})
    @Severity(SeverityLevel.NORMAL)
    @Story("Logout")
    public void verifyLogout() {
        LoginPage loginPage = new LoginPage()
                .open()
                .loginAs(ConfigManager.get().standardUsername(), ConfigManager.get().password())
                .logout();

        Assert.assertTrue(loginPage.getCurrentUrl().matches(".*(saucedemo\\.com/?|/index\\.html)$"),
                "Should return to login page after logout");
    }
}
