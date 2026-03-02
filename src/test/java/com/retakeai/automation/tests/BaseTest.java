package com.retakeai.automation.tests;

import com.retakeai.automation.driver.DriverFactory;
import com.retakeai.automation.utils.ScreenshotUtils;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base for all tests. Uses platform from config (mobile.properties).
 * For platform-specific base: AndroidBaseTest, IOSBaseTest.
 */
public abstract class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE && DriverFactory.isDriverInitialized()) {
            ScreenshotUtils.attachScreenshotToAllure("Failure screenshot");
        }
        DriverFactory.quitDriver();
    }
}
