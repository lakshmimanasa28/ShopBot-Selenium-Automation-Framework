package com.shopbot.pages;

import com.shopbot.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage extends BasePage {

    // Your Information Page
    @FindBy(id = "first-name")
    private WebElement firstNameField;

    @FindBy(id = "last-name")
    private WebElement lastNameField;

    @FindBy(id = "postal-code")
    private WebElement postalCodeField;

    @FindBy(id = "continue")
    private WebElement continueButton;

    // Overview Page
    @FindBy(css = ".inventory_item_name")
    private WebElement itemName;

    @FindBy(css = ".summary_total_label")
    private WebElement totalPrice;

    @FindBy(id = "finish")
    private WebElement finishButton;

    // Complete Page
    @FindBy(css = ".complete-header")
    private WebElement successHeader;

    @FindBy(css = ".complete-text")
    private WebElement successText;

    public CheckoutPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void fillCustomerInformation(String firstName, String lastName, String postalCode) {
        sendKeys(firstNameField, firstName);
        sendKeys(lastNameField, lastName);
        sendKeys(postalCodeField, postalCode);
        click(continueButton);
    }

    public String getItemNameInOverview() {
        return getText(itemName);
    }

    public String getTotalPrice() {
        return getText(totalPrice);
    }

    public void clickFinish() {
        click(finishButton);
    }

    public String getSuccessMessage() {
        try {
            return getText(successHeader);
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isOrderSuccessful() {
        String headerText = getSuccessMessage().trim().toUpperCase();
        return headerText.contains("THANK YOU") || headerText.contains("ORDER");
    }
}