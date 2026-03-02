package com.retakeai.automation.tests.android;

import com.retakeai.automation.core.Platform;
import com.retakeai.automation.driver.DriverFactory;
import com.retakeai.automation.tests.BaseTest;
import com.retakeai.automation.utils.ScreenshotUtils;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base for Android tests. Forces platform=ANDROID regardless of config.
 */
public abstract class AndroidBaseTest extends BaseTest {

    @Override
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initDriver(Platform.ANDROID);
    }
}
