package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutInfoPage extends BasePage {

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutInfoPage() {
        WaitUtils.waitForVisible(firstNameField);
    }

    @Step("Enter shipping info: {firstName} {lastName}, {postalCode}")
    public CheckoutOverviewPage fillInfoAndContinue(String firstName, String lastName, String postalCode) {
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(postalCodeField, postalCode);
        click(continueButton);
        return new CheckoutOverviewPage();
    }

    @Step("Attempt to continue with invalid info")
    public CheckoutInfoPage attemptContinue(String firstName, String lastName, String postalCode) {
        if (firstName != null) type(firstNameField, firstName);
        if (lastName != null) type(lastNameField, lastName);
        if (postalCode != null) type(postalCodeField, postalCode);
        click(continueButton);
        return this;
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }
}
