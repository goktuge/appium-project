package com.retakeai.automation.utils;

import com.retakeai.automation.core.Platform;
import com.retakeai.automation.driver.DriverFactory;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;

public final class Gestures {

    private static final PointerInput FINGER = new PointerInput(PointerInput.Kind.TOUCH, "finger");

    private Gestures() {}

    public static void tap(WebElement element) {
        Point location = element.getLocation();
        Dimension size = element.getSize();
        int x = location.getX() + size.getWidth() / 2;
        int y = location.getY() + size.getHeight() / 2;
        tap(x, y);
    }

    public static void tap(int x, int y) {
        AppiumDriver driver = DriverFactory.getDriver();
        Sequence tap = new Sequence(FINGER, 1)
                .addAction(FINGER.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y))
                .addAction(FINGER.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(FINGER, Duration.ofMillis(50)))
                .addAction(FINGER.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(tap));
    }

    public static void swipe(Direction direction, int durationMs) {
        AppiumDriver driver = DriverFactory.getDriver();
        Dimension size = driver.manage().window().getSize();
        int startX = size.getWidth() / 2;
        int startY = size.getHeight() / 2;
        int endX, endY;

        switch (direction) {
            case UP:
                endX = startX;
                endY = (int) (startY * 0.2);
                break;
            case DOWN:
                endX = startX;
                endY = (int) (startY * 1.8);
                break;
            case LEFT:
                endX = (int) (startX * 0.2);
                endY = startY;
                break;
            case RIGHT:
                endX = (int) (startX * 1.8);
                endY = startY;
                break;
            default:
                throw new IllegalArgumentException("Unknown direction: " + direction);
        }

        Sequence swipe = new Sequence(FINGER, 1)
                .addAction(FINGER.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                .addAction(FINGER.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(FINGER.createPointerMove(Duration.ofMillis(durationMs), PointerInput.Origin.viewport(), endX, endY))
                .addAction(FINGER.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
    }

    /**
     * Scroll to element by text. Android: UiScrollable. iOS: accessibilityId (no scroll).
     */
    public static void scrollToElement(String text) {
        AppiumDriver driver = DriverFactory.getDriver();
        Platform platform = DriverFactory.getPlatform();
        if (platform == Platform.ANDROID) {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"" + text + "\"))"));
        } else {
            driver.findElement(AppiumBy.accessibilityId(text));
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}
