package com.shopbot.pages;

import com.shopbot.base.BasePage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class ProblemUserPage extends BasePage {


@FindBy(css = "img.inventory_item_img")
private List<WebElement> productImages;

@FindBy(css = "[data-test='add-to-cart-sauce-labs-backpack']")
private WebElement addBackpackButton;

@FindBy(css = ".inventory_item_name")
private List<WebElement> productNames;

public ProblemUserPage(WebDriver driver) {
    super(driver);
    PageFactory.initElements(driver, this);
}

/**
 * Correct way to detect broken images using JavaScript
 */
public int getBrokenImageCount() {
    int brokenCount = 0;

    JavascriptExecutor js = (JavascriptExecutor) driver;

    for (WebElement img : productImages) {
        Boolean isBroken = (Boolean) js.executeScript(
                "return arguments[0].naturalWidth == 0;", img);

        if (isBroken) {
            brokenCount++;
        }
    }
    return brokenCount;
}

public boolean hasBrokenImages() {
    return getBrokenImageCount() > 0;
}

public void addBackpackToCart() {
    try {
        click(addBackpackButton);
        System.out.println("✅ Add to cart button clicked");
    } catch (Exception e) {
        System.out.println("⚠️ Add to cart behavior may be inconsistent");
    }
}

public boolean areProductNamesVisible() {
    return !productNames.isEmpty() && getText(productNames.get(0)) != null;
}

public String getFirstProductName() {
    if (!productNames.isEmpty()) {
        return getText(productNames.get(0));
    }
    return "";
}


}
