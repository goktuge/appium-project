package com.retakeai.automation.pages.android;

import com.retakeai.automation.pages.HomePage;
import com.retakeai.automation.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;

/**
 * Android implementation of Home/Welcome screen.
 * Locators from uiautomator dump.
 */
public class AndroidHomePage extends AndroidBasePage implements HomePage {

    private static final String GET_STARTED_BUTTON = "content-desc=Get Started";
    private static final String HOME_INDICATOR = "content-desc=Highlight your natural beauty";

    public AndroidHomePage(io.appium.java_client.AppiumDriver driver) {
        super(driver);
    }

    @Override
    @Step("Verify Home/Welcome screen is displayed (Android)")
    public boolean isDisplayed() {
        return WaitUtils.waitForElementPresent(getLocator(HOME_INDICATOR), 10);
    }

    @Override
    @Step("Tap Get Started button (Android)")
    public void tapGetStarted() {
        WebElement btn = WaitUtils.waitForElementClickable(getLocator(GET_STARTED_BUTTON));
        btn.click();
    }
}
