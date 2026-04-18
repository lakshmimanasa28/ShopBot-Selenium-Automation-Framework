package com.shopbot.pages;

import com.shopbot.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ProductslistPage extends BasePage {    

    // Locators
    @FindBy(css = ".inventory_list .inventory_item")
    private List<WebElement> productItems;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(css = ".inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> productPrices;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement burgerMenu;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;

    // Constructor
    public ProductslistPage(WebDriver driver) {      // ← Your class name
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isProductListDisplayed() {
        return !productItems.isEmpty();
    }

    public int getProductCount() {
        return productItems.size();
    }

    public void sortBy(String option) {
        Select select = new Select(sortDropdown);
        select.selectByVisibleText(option);
    }

    public String getFirstProductName() {
        return getText(productNames.get(0));
    }

    public String getFirstProductPrice() {
        return getText(productPrices.get(0));
    }

    public void addFirstProductToCart() {
        WebElement addButton = driver.findElement(
            org.openqa.selenium.By.xpath("(//button[contains(text(),'Add to cart')])[1]")
        );
        click(addButton);
    }

    public void logout() {
        click(burgerMenu);
        click(logoutLink);
    }
}