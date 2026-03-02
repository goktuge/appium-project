package com.retakeai.automation.tests.ios;

import com.retakeai.automation.core.Platform;
import com.retakeai.automation.driver.DriverFactory;
import com.retakeai.automation.tests.BaseTest;
import org.testng.annotations.BeforeMethod;

/**
 * Base for iOS tests. Forces platform=IOS regardless of config.
 */
public abstract class IOSBaseTest extends BaseTest {

    @Override
    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initDriver(Platform.IOS);
    }
}
