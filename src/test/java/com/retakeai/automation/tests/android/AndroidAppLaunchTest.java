package com.retakeai.automation.tests.android;

import com.retakeai.automation.pages.PageFactory;
import com.retakeai.automation.utils.ScreenshotUtils;
import org.testng.annotations.Test;

public class AndroidAppLaunchTest extends AndroidBaseTest {

    @Test(groups = "android", description = "Android: App launches and Home screen is visible")
    public void testAppLaunch() {
        PageFactory.homePage().isDisplayed();
        ScreenshotUtils.attachScreenshotToAllure("Android Home screen after launch");
    }
}
