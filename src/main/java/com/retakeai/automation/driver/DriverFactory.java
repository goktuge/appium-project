package com.retakeai.automation.driver;

import com.retakeai.automation.config.ConfigReader;
import com.retakeai.automation.core.Platform;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

/**
 * Cross-platform driver factory.
 * Creates AndroidDriver or IOSDriver based on config platform, returns AppiumDriver for common API.
 */
public final class DriverFactory {

    private static final ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();
    private static final ThreadLocal<Platform> platformOverride = new ThreadLocal<>();
    private static final ConfigReader config = new ConfigReader();

    private DriverFactory() {}

    @SuppressWarnings("unchecked")
    public static <D extends AppiumDriver> D getDriver() {
        if (driver.get() == null) {
            throw new IllegalStateException("Driver not initialized. Call initDriver() first.");
        }
        return (D) driver.get();
    }

    public static Platform getPlatform() {
        Platform p = platformOverride.get();
        return p != null ? p : config.getPlatform();
    }

    public static void initDriver() {
        initDriver(config.getPlatform());
    }

    public static void initDriver(Platform platform) {
        platformOverride.set(platform);
        try {
            URL url = new URL(config.getAppiumServerUrl());
            driver.set(createDriver(platform, url));
        } catch (Exception e) {
            throw new IllegalStateException("Failed to create Appium driver for " + platform, e);
        }
    }

    private static AppiumDriver createDriver(Platform platform, URL url) {
        if (platform == Platform.ANDROID) {
            return createAndroidDriver(url);
        }
        return createIosDriver(url);
    }

    private static AndroidDriver createAndroidDriver(URL url) {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName(config.getAndroidAutomationName());
        options.setDeviceName(config.getAndroidDeviceName());
        options.setAppPackage(config.getAndroidPackageName());
        options.setAppActivity(config.getAndroidAppActivity());
        options.setNewCommandTimeout(Duration.ofSeconds(config.getNewCommandTimeout()));
        options.setNoReset(config.isNoReset());

        String appPath = config.getAppPath();
        if (appPath != null && !appPath.isBlank()) {
            Path path = Paths.get(appPath);
            if (path.toFile().exists()) {
                options.setApp(path.toAbsolutePath().toString());
            }
        }
        return new AndroidDriver(url, options);
    }

    private static IOSDriver createIosDriver(URL url) {
        XCUITestOptions options = new XCUITestOptions();
        options.setPlatformName("iOS");
        options.setAutomationName(config.getIosAutomationName());
        options.setDeviceName(config.getIosDeviceName());
        options.setBundleId(config.getIosBundleId());
        options.setNewCommandTimeout(Duration.ofSeconds(config.getNewCommandTimeout()));
        options.setNoReset(config.isNoReset());

        String udid = config.getIosUdid();
        if (udid != null && !udid.isBlank()) {
            options.setUdid(udid);
        }

        String appPath = config.getAppPath();
        if (appPath != null && !appPath.isBlank()) {
            Path path = Paths.get(appPath);
            if (path.toFile().exists()) {
                options.setApp(path.toAbsolutePath().toString());
            }
        }
        return new IOSDriver(url, options);
    }

    public static void quitDriver() {
        AppiumDriver d = driver.get();
        if (d != null) {
            d.quit();
            driver.remove();
        }
        platformOverride.remove();
    }

    public static boolean isDriverInitialized() {
        return driver.get() != null;
    }
}
