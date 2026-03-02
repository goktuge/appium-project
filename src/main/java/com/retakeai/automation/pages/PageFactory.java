package com.retakeai.automation.pages;

import com.retakeai.automation.driver.DriverFactory;
import com.retakeai.automation.pages.android.AndroidHomePage;
import com.retakeai.automation.pages.ios.IOSHomePage;
import com.retakeai.automation.core.Platform;
import io.appium.java_client.AppiumDriver;

/**
 * Factory for creating platform-specific Page implementations.
 */
public final class PageFactory {

    private PageFactory() {}

    public static HomePage homePage() {
        return create(DriverFactory.getDriver(), DriverFactory.getPlatform(),
                AndroidHomePage::new, IOSHomePage::new);
    }

    private static <T> T create(AppiumDriver driver, Platform platform,
                                java.util.function.Function<AppiumDriver, T> androidFactory,
                                java.util.function.Function<AppiumDriver, T> iosFactory) {
        return platform == Platform.ANDROID ? androidFactory.apply(driver) : iosFactory.apply(driver);
    }
}
