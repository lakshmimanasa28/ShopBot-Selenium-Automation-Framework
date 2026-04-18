package com.shopbot.tests;

import com.shopbot.base.BaseTest;
import com.shopbot.pages.LoginPage;
import com.shopbot.pages.ProductslistPage;   // ← Only ONE import for ProductslistPage
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][]{
                {"standard_user", "secret_sauce", true, ""},
                {"locked_out_user", "secret_sauce", false, "Epic sadface: Sorry, this user has been locked out."},
                {"", "", false, "Epic sadface: Username is required"},
                {"invalid_user", "secret_sauce", false, "Epic sadface: Username and password do not match any user in this service"}
        };
    }

    @Test(dataProvider = "loginData", priority = 1)
    public void testLoginScenarios(String username, String password, boolean shouldLoginSuccessfully, String expectedError) {

        LoginPage loginPage = new LoginPage(driver);

        
        loginPage.login(username, password);

        if (shouldLoginSuccessfully) {
            
            ProductslistPage productslistPage = new ProductslistPage(driver);

            Assert.assertTrue(productslistPage.isProductListDisplayed(),
                    "Product listing page should be displayed after successful login");
            System.out.println("Login successful for user: " + username);
        } else {
            
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                    "Error message should be displayed for invalid login");
            Assert.assertEquals(loginPage.getErrorMessage(), expectedError,
                    "Error message text does not match");
            System.out.println("Error verified for user: " + username);
        }
    }
}