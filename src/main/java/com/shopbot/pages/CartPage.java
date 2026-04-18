package com.shopbot.pages;

import com.shopbot.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(css = "[data-test='shopping-cart-link']")
    private WebElement cartIcon;

    @FindBy(css = "[data-test='shopping-cart-badge']")
    private WebElement cartBadge;

    @FindBy(css = ".cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    public CartPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickCartIcon() {
        click(cartIcon);
    }

    public String getCartBadgeCount() {
        try {
            return getText(cartBadge);
        } catch (Exception e) {
            return "0";
        }
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public boolean isItemInCart(String productName) {
        for (WebElement item : cartItems) {
            try {
                WebElement nameElement = item.findElement(By.cssSelector(".inventory_item_name"));
                if (getText(nameElement).contains(productName)) {
                    return true;
                }
            } catch (Exception ignored) {}
        }
        return false;
    }

    public void removeItem(String productName) {
        String normalized = productName.toLowerCase().replace(" ", "-").replace("(", "").replace(")", "");
        String removeId = "remove-" + normalized;
        WebElement removeBtn = driver.findElement(By.id(removeId));
        click(removeBtn);
    }

    public void clickCheckout() {
        click(checkoutButton);
    }
}