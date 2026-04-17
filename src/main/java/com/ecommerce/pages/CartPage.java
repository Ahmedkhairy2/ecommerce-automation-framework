package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends BasePage {

    private final By cartList = By.className("cart_list");
    private final By cartItems = By.className("cart_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");

    public CartPage() {
        WaitUtils.waitForVisible(cartList);
        log.info("Cart page loaded");
    }

    public int getItemCount() {
        return countElements(cartItems);
    }

    public List<String> getItemNames() {
        return driver.findElements(itemNames).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public boolean hasItem(String productName) {
        return getItemNames().contains(productName);
    }

    @Step("Click checkout")
    public CheckoutInfoPage clickCheckout() {
        click(checkoutButton);
        return new CheckoutInfoPage();
    }

    @Step("Continue shopping")
    public ProductsPage continueShopping() {
        click(continueShoppingButton);
        return new ProductsPage();
    }
}
