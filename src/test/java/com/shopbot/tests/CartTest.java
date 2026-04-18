package com.shopbot.tests;

import com.shopbot.base.BaseTest;
import com.shopbot.pages.CartPage;
import com.shopbot.pages.LoginPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light";

    @Test(priority = 1)
    public void verifyAddOneProductToCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        
        driver.findElement(By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']")).click();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();

        
        waitForCartToLoad();

        String badge = cartPage.getCartBadgeCount();

        Assert.assertEquals(badge, "1", "Cart badge should show 1 after adding one product");
        Assert.assertTrue(cartPage.isItemInCart(BACKPACK), "Backpack should be visible in cart");

        System.out.println("verifyAddOneProductToCart PASSED");
    }

    @Test(priority = 2)
    public void verifyAddTwoProductsToCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        driver.findElement(By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']")).click();
        driver.findElement(By.cssSelector("[data-test='add-to-cart-sauce-labs-bike-light']")).click();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();

        waitForCartToLoad();

        String badge = cartPage.getCartBadgeCount();

        Assert.assertEquals(badge, "2", "Cart badge should show 2 after adding two products");

        System.out.println("✅ verifyAddTwoProductsToCart PASSED");
    }

    @Test(priority = 3)
    public void verifyRemoveProductFromCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        driver.findElement(By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']")).click();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();

        cartPage.removeItem(BACKPACK);

        String badgeAfter = cartPage.getCartBadgeCount();
        Assert.assertEquals(badgeAfter, "0", "Cart should be empty after removal");

        System.out.println("verifyRemoveProductFromCart PASSED");
    }

    @Test(priority = 4)
    public void verifyCartPersistsAfterNavigation() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        driver.findElement(By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']")).click();

        driver.navigate().refresh();

        CartPage cartPage = new CartPage(driver);
        String badge = cartPage.getCartBadgeCount();

        Assert.assertEquals(badge, "1", "Cart should retain item after refresh");

        System.out.println("verifyCartPersistsAfterNavigation PASSED");
    }

   
    private void waitForCartToLoad() {
        try {
            Thread.sleep(800);   
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}