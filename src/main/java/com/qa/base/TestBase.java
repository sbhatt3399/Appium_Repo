package com.qa.base;

import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class TestBase {
	
	public static final ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();
	public static final ThreadLocal<AppiumDriverLocalService> server = new ThreadLocal<>();
	public static final ThreadLocal<String> screenshotBase64 = new ThreadLocal<>();
    
    public static AppiumDriver getDriver() {
        return driver.get();
    }

    public static String getScreenshotBase64() {
        return screenshotBase64.get();
    }
    
    
    
    public void setUp(String platform, String deviceName, String port) {

        // 1. Start the Appium server
        AppiumServiceBuilder builder = new AppiumServiceBuilder()
                .withIPAddress("127.0.0.1")
                .usingPort(Integer.parseInt(port))
                .withTimeout(Duration.ofSeconds(60))
                .withLogFile(new File("target/appium-" + platform + ".log"));

        AppiumDriverLocalService service = AppiumDriverLocalService.buildService(builder);
        service.start();
        server.set(service);

        // 2. Create the driver for the requested platform
        AppiumDriver appiumDriver;

        if (platform.equalsIgnoreCase("Android")) {
            UiAutomator2Options options = new UiAutomator2Options()
                    .setPlatformName("Android")
                    .setAutomationName("UiAutomator2")
                    .setDeviceName(deviceName)
                    .setApp("C:\\Users\\SEEMA PC\\OneDrive\\Documents\\ProjectsWS\\Nov_Appium_WS\\com.qa.mobileAutomation\\src\\test\\resources\\appfiles\\General-Store.apk")
                    .setAutoGrantPermissions(true);

            appiumDriver = new AndroidDriver(service.getUrl(), options);

        } else if (platform.equalsIgnoreCase("iOS")) {
            XCUITestOptions options = new XCUITestOptions()
                    .setPlatformName("iOS")
                    .setAutomationName("XCUITest")
                    .setDeviceName(deviceName)
                    .setApp("/com.qa.mobileAutomation/src/test/resources/appfiles/ApiDemos-debug.apk")
                    .setAutoAcceptAlerts(true);

            appiumDriver = new IOSDriver(service.getUrl(), options);

        } else {
            throw new IllegalArgumentException("Invalid platform: " + platform);
        }

        appiumDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.set(appiumDriver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        screenshotBase64.remove();
        AppiumDriver appiumDriver = driver.get();
        if (appiumDriver != null) {
            try {
                if (result.getStatus() == ITestResult.FAILURE) {
                    screenshotBase64.set(appiumDriver.getScreenshotAs(OutputType.BASE64));
                    File reportsDir = new File(System.getProperty("user.dir"), "reports");
                    reportsDir.mkdirs();
                    File screenshot = new File(reportsDir, result.getMethod().getMethodName() + ".png");
                    FileUtils.copyFile(appiumDriver.getScreenshotAs(OutputType.FILE), screenshot);
                }
            } catch (Exception ignored) {
            } finally {
                try {
                    appiumDriver.quit();
                } finally {
                    driver.remove();
                }
            }
        }

        AppiumDriverLocalService service = server.get();
        if (service != null) {
            try {
                service.stop();
            } finally {
                server.remove();
            }
        }
    }

}
