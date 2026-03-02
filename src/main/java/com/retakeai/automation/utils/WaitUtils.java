package com.retakeai.automation.utils;

import com.retakeai.automation.driver.DriverFactory;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.AppiumFluentWait;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;

/**
 * Mobile-optimized explicit waits using AppiumFluentWait.
 * Ignores StaleElementReferenceException during polling (common on mobile).
 */
public final class WaitUtils {

    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(30);
    private static final Duration POLL_INTERVAL = Duration.ofMillis(500);

    private WaitUtils() {}

    private static int resolveTimeout(int... timeoutSeconds) {
        return timeoutSeconds.length > 0 ? timeoutSeconds[0] : (int) DEFAULT_TIMEOUT.getSeconds();
    }

    private static FluentWait<AppiumDriver> createWait(int timeoutSeconds) {
        AppiumDriver driver = DriverFactory.getDriver();
        return new AppiumFluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(POLL_INTERVAL)
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);
    }

    public static WebElement waitForElementVisible(By locator, int... timeoutSeconds) {
        return createWait(resolveTimeout(timeoutSeconds)).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForElementClickable(By locator, int... timeoutSeconds) {
        return createWait(resolveTimeout(timeoutSeconds)).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static boolean waitForElementPresent(By locator, int... timeoutSeconds) {
        return createWait(resolveTimeout(timeoutSeconds)).until(ExpectedConditions.presenceOfElementLocated(locator)) != null;
    }

    public static void waitForElementInvisible(By locator, int... timeoutSeconds) {
        createWait(resolveTimeout(timeoutSeconds)).until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }
}
