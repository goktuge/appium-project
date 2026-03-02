package com.retakeai.automation.pages;

import com.retakeai.automation.core.LocatorResolver;
import com.retakeai.automation.core.Platform;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

/**
 * Base for platform-specific page implementations.
 * Subclasses: AndroidBasePage, IOSBasePage.
 */
public abstract class BasePage {

    protected final AppiumDriver driver;
    protected final Platform platform;

    protected BasePage(AppiumDriver driver, Platform platform) {
        this.driver = driver;
        this.platform = platform;
    }

    protected By getLocator(String locatorStr) {
        if (locatorStr == null || locatorStr.isBlank()) {
            throw new IllegalArgumentException("Locator cannot be empty");
        }
        return LocatorResolver.resolve(platform, locatorStr);
    }
}
