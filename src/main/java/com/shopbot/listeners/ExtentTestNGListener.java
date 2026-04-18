package com.shopbot.listeners;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.shopbot.base.BaseTest;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

public class ExtentTestNGListener implements ITestListener {


private static ExtentReports extent;
private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

@Override
public void onStart(ITestContext context) {

    String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

    String reportPath = System.getProperty("user.dir") +
            "/ExtentReports/ExtentReport_" + timestamp + ".html";

    // Create folder if not exists
    new File(System.getProperty("user.dir") + "/ExtentReports").mkdirs();

    ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
    spark.config().setDocumentTitle("ShopBot Automation Report");
    spark.config().setReportName("Execution Report");

    extent = new ExtentReports();
    extent.attachReporter(spark);
}

@Override
public void onTestStart(ITestResult result) {

    // 🔥 UNIQUE NAME (fixes DataProvider issue)
    String testName = result.getMethod().getMethodName();

    Object[] params = result.getParameters();
    if (params != null && params.length > 0) {
        testName += " - " + Arrays.toString(params);
    }

    ExtentTest extentTest = extent.createTest(testName);

    // Optional: group by class
    extentTest.assignCategory(result.getTestClass().getName());

    test.set(extentTest);
}

@Override
public void onTestSuccess(ITestResult result) {
    test.get().log(Status.PASS, "✅ Test Passed");
}

@Override
public void onTestFailure(ITestResult result) {

    test.get().log(Status.FAIL, "❌ Test Failed: " + result.getThrowable());

    try {
        // 📸 Capture screenshot
        String screenshotPath = BaseTest.captureScreenshot(result.getMethod().getMethodName());

        test.get().addScreenCaptureFromPath(screenshotPath);

    } catch (Exception e) {
        test.get().log(Status.WARNING, "Screenshot failed: " + e.getMessage());
    }
}

@Override
public void onTestSkipped(ITestResult result) {
    test.get().log(Status.SKIP, "⚠️ Test Skipped");
}

@Override
public void onFinish(ITestContext context) {
    if (extent != null) {
        extent.flush();
    }
}


}
