package com.retakeai.automation.config;

import com.retakeai.automation.core.Platform;

import java.io.IOException;
import java.util.Locale;
import java.io.InputStream;
import java.util.Properties;

/**
 * Cross-platform configuration.
 * Reads mobile.properties, resolves platform-specific values based on platform.
 */
public final class ConfigReader {

    private static final String CONFIG_FILE = "mobile.properties";
    private final Properties properties = new Properties();
    private final Platform platform;

    public ConfigReader() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (is == null) {
                throw new IllegalStateException(CONFIG_FILE + " not found in classpath");
            }
            properties.load(is);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load " + CONFIG_FILE, e);
        }
        this.platform = Platform.valueOf(properties.getProperty("platform", "Android").trim().toUpperCase(Locale.ROOT));
    }

    public ConfigReader(Platform platform) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (is == null) throw new IllegalStateException(CONFIG_FILE + " not found");
            properties.load(is);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to load " + CONFIG_FILE, e);
        }
        this.platform = platform;
    }

    public Platform getPlatform() {
        return platform;
    }

    public String getAppiumServerUrl() {
        return getRequired("appiumServerUrl");
    }

    public int getNewCommandTimeout() {
        return Integer.parseInt(get("newCommandTimeout", "300"));
    }

    public boolean isNoReset() {
        return Boolean.parseBoolean(get("noReset", "false"));
    }

    public String getAppPath() {
        return get("appPath", "");
    }

    // --- Android-specific ---
    public String getAndroidPackageName() {
        return get("android.packageName", "");
    }

    public String getAndroidAppActivity() {
        return get("android.appActivity", "");
    }

    public String getAndroidAutomationName() {
        return get("android.automationName", "UiAutomator2");
    }

    public String getAndroidDeviceName() {
        return get("android.deviceName", "emulator-5554");
    }

    // --- iOS-specific ---
    public String getIosBundleId() {
        return get("ios.bundleId", "");
    }

    public String getIosAutomationName() {
        return get("ios.automationName", "XCUITest");
    }

    public String getIosDeviceName() {
        return get("ios.deviceName", "iPhone 15");
    }

    public String getIosUdid() {
        return get("ios.udid", "");
    }

    private String getRequired(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required property: " + key);
        }
        return value.trim();
    }

    private String get(String key, String defaultValue) {
        String value = properties.getProperty(key);
        return (value == null || value.isBlank()) ? defaultValue : value.trim();
    }
}
