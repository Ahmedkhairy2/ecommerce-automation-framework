package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.config.ConfigManager;
import com.ecommerce.pages.*;
import com.ecommerce.utils.TestDataProvider;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Shopping")
@Feature("Checkout")
public class CheckoutTests extends BaseTest {

    private ProductsPage productsPage;

    @BeforeMethod(alwaysRun = true, dependsOnMethods = "setUp")
    public void loginBeforeTest() {
        productsPage = new LoginPage()
                .open()
                .loginAs(ConfigManager.get().standardUsername(), ConfigManager.get().password());
    }

    @Test(description = "End-to-end checkout with single product", groups = {"smoke", "regression"})
    @Severity(SeverityLevel.BLOCKER)
    @Story("Happy path checkout")
    @Description("Add product → cart → info → overview → finish → confirmation page visible.")
    public void verifyEndToEndCheckout() {
        CheckoutCompletePage confirmation = productsPage
                .addProductToCart("Sauce Labs Backpack")
                .goToCart()
                .clickCheckout()
                .fillInfoAndContinue("John", "Doe", "12345")
                .finishCheckout();

        Assert.assertTrue(confirmation.isOrderSuccessful(),
                "Order confirmation page should be displayed");
        Assert.assertEquals(confirmation.getConfirmationHeader(), "Thank you for your order!",
                "Confirmation header mismatch");
    }

    @Test(description = "Checkout with multiple products calculates totals", groups = {"regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Story("Multi-item checkout")
    public void verifyCheckoutWithMultipleProducts() {
        CheckoutOverviewPage overview = productsPage
                .addProductToCart("Sauce Labs Backpack")
                .addProductToCart("Sauce Labs Bike Light")
                .goToCart()
                .clickCheckout()
                .fillInfoAndContinue("Jane", "Smith", "54321");

        Assert.assertTrue(overview.getItemTotal().contains("Item total"),
                "Item total should be displayed");
        Assert.assertTrue(overview.getTotal().contains("Total"),
                "Order total should be displayed");

        CheckoutCompletePage confirmation = overview.finishCheckout();
        Assert.assertTrue(confirmation.isOrderSuccessful());
    }

    @Test(description = "Checkout form validates required fields",
            dataProvider = "invalidCheckoutInfo", dataProviderClass = TestDataProvider.class,
            groups = {"regression"})
    @Severity(SeverityLevel.NORMAL)
    @Story("Checkout validation")
    public void verifyCheckoutFormValidation(String firstName, String lastName,
                                             String postalCode, String expectedError) {
        CheckoutInfoPage infoPage = productsPage
                .addProductToCart("Sauce Labs Backpack")
                .goToCart()
                .clickCheckout()
                .attemptContinue(firstName, lastName, postalCode);

        Assert.assertTrue(infoPage.isErrorDisplayed(), "Error should be displayed");
        Assert.assertEquals(infoPage.getErrorMessage(), expectedError,
                "Validation error message mismatch");
    }

    @Test(description = "User can cancel checkout and return to products", groups = {"regression"})
    @Severity(SeverityLevel.MINOR)
    @Story("Cancel checkout")
    public void verifyCancelCheckout() {
        ProductsPage afterCancel = productsPage
                .addProductToCart("Sauce Labs Backpack")
                .goToCart()
                .clickCheckout()
                .fillInfoAndContinue("John", "Doe", "12345")
                .cancelCheckout();

        Assert.assertTrue(afterCancel.isLoaded(),
                "Should return to products page after canceling checkout");
        Assert.assertEquals(afterCancel.getCartItemCount(), 1,
                "Cart should retain the item after canceling");
    }
}
