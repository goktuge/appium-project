package com.retakeai.automation.utils;

import com.retakeai.automation.driver.DriverFactory;
import io.appium.java_client.AppiumDriver;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public final class ScreenshotUtils {

    private ScreenshotUtils() {}

    public static byte[] takeScreenshot() {
        AppiumDriver driver = DriverFactory.getDriver();
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }

    public static void attachScreenshotToAllure(String name) {
        byte[] screenshot = takeScreenshot();
        Allure.addAttachment(name, new java.io.ByteArrayInputStream(screenshot));
    }
}
