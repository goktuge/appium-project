package com.retakeai.automation.tests.ios;

import com.retakeai.automation.pages.PageFactory;
import com.retakeai.automation.utils.ScreenshotUtils;
import org.testng.annotations.Test;

public class IOSAppLaunchTest extends IOSBaseTest {

    @Test(groups = "ios", description = "iOS: App launches and Home screen is visible")
    public void testAppLaunch() {
        PageFactory.homePage().isDisplayed();
        ScreenshotUtils.attachScreenshotToAllure("iOS Home screen after launch");
    }
}
