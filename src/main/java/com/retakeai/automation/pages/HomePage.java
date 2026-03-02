package com.retakeai.automation.pages;

/**
 * Contract for Home/Welcome screen.
 * Implementations: AndroidHomePage, IOSHomePage.
 */
public interface HomePage {

    boolean isDisplayed();

    void tapGetStarted();
}
