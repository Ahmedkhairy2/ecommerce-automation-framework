package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class ProductsPage extends BasePage {

    private final By pageTitle = By.cssSelector(".title");
    private final By inventoryList = By.className("inventory_list");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");

    public ProductsPage() {
        WaitUtils.waitForVisible(inventoryList);
        log.info("Products page loaded");
    }

    public String getTitleText() {
        return getText(pageTitle);
    }

    public boolean isLoaded() {
        return getCurrentUrl().contains("/inventory.html") && isDisplayed(inventoryList);
    }

    @Step("Add product to cart: {productName}")
    public ProductsPage addProductToCart(String productName) {
        By addBtn = By.id("add-to-cart-" + formatProductId(productName));
        click(addBtn);
        log.info("Added to cart: {}", productName);
        return this;
    }

    @Step("Remove product from cart: {productName}")
    public ProductsPage removeProductFromCart(String productName) {
        By removeBtn = By.id("remove-" + formatProductId(productName));
        click(removeBtn);
        return this;
    }

    public int getCartItemCount() {
        if (countElements(cartBadge) == 0) return 0;
        return Integer.parseInt(getText(cartBadge));
    }

    public boolean isCartBadgeVisible() {
        return countElements(cartBadge) > 0;
    }

    @Step("Navigate to cart")
    public CartPage goToCart() {
        click(cartLink);
        return new CartPage();
    }

    @Step("Logout")
    public LoginPage logout() {
        click(menuButton);
        click(logoutLink);
        return new LoginPage();
    }

    private String formatProductId(String productName) {
        return productName.toLowerCase().replace(" ", "-").replace("(", "").replace(")", "");
    }
}
