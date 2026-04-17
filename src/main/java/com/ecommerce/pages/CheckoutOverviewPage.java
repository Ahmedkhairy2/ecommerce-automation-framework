package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class CheckoutOverviewPage extends BasePage {

    private final By summaryInfo = By.className("summary_info");
    private final By itemTotal = By.className("summary_subtotal_label");
    private final By tax = By.className("summary_tax_label");
    private final By total = By.className("summary_total_label");
    private final By finishButton = By.id("finish");
    private final By cancelButton = By.id("cancel");

    public CheckoutOverviewPage() {
        WaitUtils.waitForVisible(summaryInfo);
    }

    public String getItemTotal() {
        return getText(itemTotal);
    }

    public String getTax() {
        return getText(tax);
    }

    public String getTotal() {
        return getText(total);
    }

    @Step("Finish checkout")
    public CheckoutCompletePage finishCheckout() {
        click(finishButton);
        return new CheckoutCompletePage();
    }

    @Step("Cancel checkout")
    public ProductsPage cancelCheckout() {
        click(cancelButton);
        return new ProductsPage();
    }
}
