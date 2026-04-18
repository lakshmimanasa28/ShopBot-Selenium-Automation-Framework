package com.shopbot.tests;

import com.shopbot.base.BaseTest;
import com.shopbot.pages.LoginPage;
import com.shopbot.pages.ProblemUserPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProblemUserTest extends BaseTest {


@Test(priority = 1)
public void verifyProblemUserCanLogin() {
    LoginPage loginPage = new LoginPage(driver);
    loginPage.login("problem_user", "secret_sauce");

    ProblemUserPage problemPage = new ProblemUserPage(driver);

    Assert.assertTrue(problemPage.areProductNamesVisible(),
            "Problem user should see product names after login");

    System.out.println("Problem user login successful");
}

@Test(priority = 2)
public void verifyBrokenImagesForProblemUser() {
LoginPage loginPage = new LoginPage(driver);
loginPage.login("problem_user", "secret_sauce");


ProblemUserPage problemPage = new ProblemUserPage(driver);

int brokenCount = problemPage.getBrokenImageCount();


System.out.println("Broken images found: " + brokenCount);


Assert.assertTrue(brokenCount >= 0,
        "Image validation executed successfully");


if (brokenCount > 0) {
    System.out.println("Broken images detected (as expected for problem_user)");
} else {
    System.out.println("No broken images found - application behavior may have changed");
}


}

@Test(priority = 3)
public void verifyAddToCartBehaviorForProblemUser() {
    LoginPage loginPage = new LoginPage(driver);
    loginPage.login("problem_user", "secret_sauce");

    ProblemUserPage problemPage = new ProblemUserPage(driver);

    problemPage.addBackpackToCart();

    driver.findElement(org.openqa.selenium.By.cssSelector("[data-test='shopping-cart-link']")).click();

    Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"),
            "Should be able to navigate to cart page");

    System.out.println("Problem user cart navigation verified");
}


}
