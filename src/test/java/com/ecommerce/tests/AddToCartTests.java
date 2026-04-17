package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.config.ConfigManager;
import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.ProductsPage;
import com.ecommerce.utils.TestDataProvider;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Shopping")
@Feature("Add to Cart")
public class AddToCartTests extends BaseTest {

    private ProductsPage productsPage;

    @BeforeMethod(alwaysRun = true, dependsOnMethods = "setUp")
    public void loginBeforeTest() {
        productsPage = new LoginPage()
                .open()
                .loginAs(ConfigManager.get().standardUsername(), ConfigManager.get().password());
    }

    @Test(description = "Add single product to cart increments badge",
            dataProvider = "products", dataProviderClass = TestDataProvider.class,
            groups = {"smoke", "regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Story("Single product add")
    public void verifyAddSingleProduct(String productName) {
        productsPage.addProductToCart(productName);

        Assert.assertEquals(productsPage.getCartItemCount(), 1,
                "Cart badge should show 1 item after adding one product");

        CartPage cart = productsPage.goToCart();
        Assert.assertTrue(cart.hasItem(productName),
                "Cart should contain the added product: " + productName);
    }

    @Test(description = "Add multiple products to cart",
            dataProvider = "multipleProducts", dataProviderClass = TestDataProvider.class,
            groups = {"regression"})
    @Severity(SeverityLevel.CRITICAL)
    @Story("Multiple products add")
    public void verifyAddMultipleProducts(String[] productNames) {
        for (String product : productNames) {
            productsPage.addProductToCart(product);
        }

        Assert.assertEquals(productsPage.getCartItemCount(), productNames.length,
                "Cart badge count should equal number of added products");

        CartPage cart = productsPage.goToCart();
        Assert.assertEquals(cart.getItemCount(), productNames.length,
                "Cart page should list all added products");

        for (String product : productNames) {
            Assert.assertTrue(cart.hasItem(product),
                    "Cart should contain: " + product);
        }
    }

    @Test(description = "Remove product from cart decrements badge", groups = {"regression"})
    @Severity(SeverityLevel.NORMAL)
    @Story("Remove product")
    public void verifyRemoveProduct() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        Assert.assertEquals(productsPage.getCartItemCount(), 1);

        productsPage.removeProductFromCart("Sauce Labs Backpack");
        Assert.assertFalse(productsPage.isCartBadgeVisible(),
                "Cart badge should disappear when cart becomes empty");
    }

    @Test(description = "Cart persists when continuing shopping", groups = {"regression"})
    @Severity(SeverityLevel.NORMAL)
    @Story("Cart persistence")
    public void verifyCartPersistsAfterContinueShopping() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.addProductToCart("Sauce Labs Bike Light");

        CartPage cart = productsPage.goToCart();
        Assert.assertEquals(cart.getItemCount(), 2);

        ProductsPage backToProducts = cart.continueShopping();
        Assert.assertEquals(backToProducts.getCartItemCount(), 2,
                "Cart should retain items after continuing shopping");
    }
}
