package com.retakeai.automation.pages.android;

import com.retakeai.automation.core.Platform;
import com.retakeai.automation.pages.BasePage;
import io.appium.java_client.AppiumDriver;

/**
 * Base for Android page implementations.
 */
public abstract class AndroidBasePage extends BasePage {

    protected AndroidBasePage(AppiumDriver driver) {
        super(driver, Platform.ANDROID);
    }
}
