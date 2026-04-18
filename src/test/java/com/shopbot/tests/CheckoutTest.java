package com.shopbot.tests;

import com.shopbot.base.BaseTest;
import com.shopbot.pages.CartPage;
import com.shopbot.pages.CheckoutPage;
import com.shopbot.pages.LoginPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test(priority = 1)
    public void verifyCompleteCheckoutFlow() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        driver.findElement(By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']")).click();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillCustomerInformation("Manas", "Kumar", "500001");

        String itemName = checkoutPage.getItemNameInOverview();
        String totalPrice = checkoutPage.getTotalPrice();

        Assert.assertTrue(itemName.contains("Sauce Labs Backpack"), 
                "Item name should match in summary");
        Assert.assertTrue(totalPrice.contains("32.39"), 
                "Total price should be $32.39");

        System.out.println("Order summary verified - Total: " + totalPrice);

        checkoutPage.clickFinish();

        Assert.assertTrue(checkoutPage.isOrderSuccessful(), 
                "Thank you for your order message should be displayed");

        System.out.println("verifyCompleteCheckoutFlow PASSED");
    }

    @Test(priority = 2)
    public void verifyCheckoutWithTwoItems() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        driver.findElement(By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']")).click();
        driver.findElement(By.cssSelector("[data-test='add-to-cart-sauce-labs-bike-light']")).click();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillCustomerInformation("John", "Doe", "110001");

        String totalPrice = checkoutPage.getTotalPrice();

        Assert.assertTrue(totalPrice.contains("43.18"), 
                "Total should be $43.18 for two items");

        checkoutPage.clickFinish();

        Assert.assertTrue(checkoutPage.isOrderSuccessful(), 
                "Order should be completed successfully");

        System.out.println("verifyCheckoutWithTwoItems PASSED");
    }
}