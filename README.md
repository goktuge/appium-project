# Retake AI - Cross-Platform Appium Test Automation

Appium test automation for **Retake AI: Face & Photo Editor** — **Android** and **iOS** in a single project.

## Cross-Platform Design

| Pattern | Implementation |
|---------|----------------|
| **Interface + Impl** | `HomePage` interface, `AndroidHomePage` / `IOSHomePage` implementations |
| **LocatorResolver** | Converts locator string → `By` per platform |
| **PageFactory** | `PageFactory.homePage()` — returns platform-specific implementation |
| **Config** | `mobile.properties` — `platform=Android` or `platform=IOS` |

## Prerequisites

- **Java 17+**
- **Maven** (or `mvnw.cmd`)
- **Android SDK** (for Android)
- **Xcode** (for iOS, Mac only)
- **Appium 2.x** + UiAutomator2 (Android) / XCUITest (iOS)

## Config: `mobile.properties`

```properties
platform=Android   # or IOS

# Android
android.packageName=com.codespaceapps.you
android.appActivity=.MainActivity
android.deviceName=emulator-5554

# iOS
ios.bundleId=com.codespaceapps.you
ios.deviceName=iPhone 15
```

## Build & Run

```powershell
.\mvnw.cmd clean test
.\mvnw.cmd allure:serve
```

## Project Structure

```
src/main/java/.../
├── core/
│   ├── Platform.java
│   └── LocatorResolver.java
├── config/ConfigReader.java
├── driver/DriverFactory.java
├── pages/
│   ├── HomePage.java        # Interface
│   ├── BasePage.java        # Abstract base
│   ├── PageFactory.java     # Returns platform-specific impl
│   ├── android/             # Android-only locators
│   │   ├── AndroidBasePage.java
│   │   └── AndroidHomePage.java
│   └── ios/
│       ├── IOSBasePage.java
│       └── IOSHomePage.java
└── utils/

src/test/java/.../
├── BaseTest.java
├── android/
│   ├── AndroidBaseTest.java   # initDriver(Platform.ANDROID)
│   └── AndroidAppLaunchTest.java
└── ios/
    ├── IOSBaseTest.java       # initDriver(Platform.IOS)
    └── IOSAppLaunchTest.java
```
