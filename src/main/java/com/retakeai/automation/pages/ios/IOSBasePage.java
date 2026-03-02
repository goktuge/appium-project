package com.retakeai.automation.pages.ios;

import com.retakeai.automation.core.Platform;
import com.retakeai.automation.pages.BasePage;
import io.appium.java_client.AppiumDriver;

/**
 * Base for iOS page implementations.
 */
public abstract class IOSBasePage extends BasePage {

    protected IOSBasePage(AppiumDriver driver) {
        super(driver, Platform.IOS);
    }
}
