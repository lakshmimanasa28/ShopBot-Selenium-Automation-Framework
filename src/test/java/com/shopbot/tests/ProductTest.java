package com.shopbot.tests;

import com.shopbot.base.BaseTest;
import com.shopbot.pages.LoginPage;
import com.shopbot.pages.ProductslistPage;   // ← Your class name
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @Test(priority = 1)
    public void verifyProductListingAfterLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductslistPage productPage = new ProductslistPage(driver);   

        Assert.assertTrue(productPage.isProductListDisplayed(),
                "Product listing should show at least one product after login");
        Assert.assertTrue(productPage.getProductCount() > 0,
                "At least one product should be displayed");
    }

    @Test(priority = 2)
    public void verifySortingByNameAZ() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductslistPage productPage = new ProductslistPage(driver);
        productPage.sortBy("Name (A to Z)");

        String firstProduct = productPage.getFirstProductName();
        Assert.assertEquals(firstProduct, "Sauce Labs Backpack",
                "First product after Name (A to Z) should be Sauce Labs Backpack");
    }

    @Test(priority = 3)
    public void verifySortingByPriceLowToHigh() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductslistPage productPage = new ProductslistPage(driver);
        productPage.sortBy("Price (low to high)");

        String firstPrice = productPage.getFirstProductPrice();
        Assert.assertEquals(firstPrice, "$7.99",
                "Cheapest product should appear first");
    }

    @Test(priority = 4)
    public void verifyAddToCartFromProductList() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductslistPage productPage = new ProductslistPage(driver);
        productPage.addFirstProductToCart();

        System.out.println("First product added to cart successfully");
    }
}