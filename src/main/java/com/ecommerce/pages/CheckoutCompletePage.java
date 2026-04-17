package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutCompletePage extends BasePage {

    private final By completeHeader = By.className("complete-header");
    private final By completeText = By.className("complete-text");
    private final By backHomeButton = By.id("back-to-products");
    private final By ponyExpressImage = By.className("pony_express");

    public CheckoutCompletePage() {
        WaitUtils.waitForVisible(completeHeader);
    }

    public String getConfirmationHeader() {
        return getText(completeHeader);
    }

    public String getConfirmationText() {
        return getText(completeText);
    }

    public boolean isOrderSuccessful() {
        return getCurrentUrl().contains("/checkout-complete.html")
                && isDisplayed(ponyExpressImage)
                && getConfirmationHeader().toLowerCase().contains("thank you");
    }

    @Step("Return to products")
    public ProductsPage backToProducts() {
        click(backHomeButton);
        return new ProductsPage();
    }
}
