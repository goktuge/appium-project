package com.retakeai.automation.core;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * Resolves platform-specific locator strings to Selenium By.
 * <p>
 * Android: content-desc=, id=, xpath=, text=
 * iOS: name=, id=, xpath=, label=
 */
public final class LocatorResolver {

    private LocatorResolver() {}

    public static By resolve(Platform platform, String locatorStr) {
        if (locatorStr == null || locatorStr.isBlank()) {
            throw new IllegalArgumentException("Locator cannot be empty");
        }
        return platform == Platform.ANDROID ? resolveAndroid(locatorStr) : resolveIos(locatorStr);
    }

    private static By resolveAndroid(String locator) {
        if (locator.startsWith("//") || locator.startsWith("(//")) {
            return By.xpath(locator);
        }
        if (locator.startsWith("id=")) {
            return By.id(locator.substring(3));
        }
        if (locator.startsWith("content-desc=")) {
            return By.xpath("//*[@content-desc='" + escape(locator.substring(13)) + "']");
        }
        if (locator.startsWith("text=")) {
            return By.xpath("//*[@text='" + escape(locator.substring(5)) + "']");
        }
        if (locator.startsWith("className=")) {
            return By.className(locator.substring(10));
        }
        return By.id(locator);
    }

    private static By resolveIos(String locator) {
        if (locator.startsWith("//") || locator.startsWith("(//")) {
            return By.xpath(locator);
        }
        if (locator.startsWith("id=")) {
            return AppiumBy.accessibilityId(locator.substring(3));
        }
        if (locator.startsWith("name=")) {
            return AppiumBy.accessibilityId(locator.substring(5));
        }
        if (locator.startsWith("label=")) {
            return By.xpath("//*[@label='" + escape(locator.substring(6)) + "']");
        }
        if (locator.startsWith("text=")) {
            return By.xpath("//*[@value='" + escape(locator.substring(5)) + "']");
        }
        if (locator.startsWith("className=")) {
            return By.className(locator.substring(10));
        }
        return AppiumBy.accessibilityId(locator);
    }

    private static String escape(String s) {
        return s.replace("'", "\\'");
    }
}
