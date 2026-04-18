package com.shopbot.base;

import com.shopbot.utils.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

public class BaseTest {


// ✅ Keep simple WebDriver (no ThreadLocal)
public WebDriver driver;

// ✅ Static getter for listener
private static WebDriver staticDriver;

public static WebDriver getDriver() {
    return staticDriver;
}

@BeforeMethod(alwaysRun = true)
public void setup() {
    String browser = ConfigReader.getProperty("browser").toLowerCase().trim();

    System.out.println("🚀 Launching browser: " + browser);

    if (browser.equals("chrome")) {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        HashMap<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);

        options.setExperimentalOption("prefs", prefs);

        if (Boolean.parseBoolean(ConfigReader.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }

        driver = new ChromeDriver(options);

    } else if (browser.equals("firefox")) {
        WebDriverManager.firefoxdriver().setup();
        driver = new FirefoxDriver();

    } else {
        throw new RuntimeException("Unsupported browser: " + browser);
    }

    // 🔥 assign static driver for listener usage
    staticDriver = driver;

    driver.manage().window().maximize();
    driver.get(ConfigReader.getProperty("base.url"));
}

@AfterMethod(alwaysRun = true)
public void teardown() {
    if (driver != null) {
        driver.quit();
    }
}

// 📸 Screenshot method
public static String captureScreenshot(String testName) {

    WebDriver driver = getDriver();

    String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

    File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

    String path = System.getProperty("user.dir") +
            "/screenshots/" + testName + "_" + timestamp + ".png";

    try {
        FileUtils.copyFile(src, new File(path));
    } catch (Exception e) {
        e.printStackTrace();
    }

    return path;
}


}
