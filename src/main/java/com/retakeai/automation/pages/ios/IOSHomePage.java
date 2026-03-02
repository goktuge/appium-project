package com.retakeai.automation.pages.ios;

import com.retakeai.automation.pages.HomePage;
import com.retakeai.automation.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.WebElement;

/**
 * iOS implementation of Home/Welcome screen.
 * Locators from XCUITest / Accessibility Inspector.
 */
public class IOSHomePage extends IOSBasePage implements HomePage {

    private static final String GET_STARTED_BUTTON = "name=Get Started";
    private static final String HOME_INDICATOR = "name=Highlight your natural beauty";

    public IOSHomePage(io.appium.java_client.AppiumDriver driver) {
        super(driver);
    }

    @Override
    @Step("Verify Home/Welcome screen is displayed (iOS)")
    public boolean isDisplayed() {
        return WaitUtils.waitForElementPresent(getLocator(HOME_INDICATOR), 10);
    }

    @Override
    @Step("Tap Get Started button (iOS)")
    public void tapGetStarted() {
        WebElement btn = WaitUtils.waitForElementClickable(getLocator(GET_STARTED_BUTTON));
        btn.click();
    }
}
