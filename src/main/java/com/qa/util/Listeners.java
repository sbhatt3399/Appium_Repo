package com.qa.util;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.qa.base.TestBase;

import io.appium.java_client.AppiumDriver;

public class Listeners implements ITestListener {

	private final ExtentReports extent = ExtentReporterNG.getReporterObject();
	private final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

	@Override
	public void onTestStart(ITestResult result) {
		ExtentTest test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		if (extentTest.get() != null) {
			extentTest.get().log(Status.PASS, "Test Passed");
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		ExtentTest test = extentTest.get();
		if (test == null) {
			return;
		}

		test.fail(result.getThrowable());
		String base64 = captureScreenshotBase64();
		if (base64 == null || base64.isBlank()) {
			return;
		}

		try {
			test.fail("Screenshot", MediaEntityBuilder.createScreenCaptureFromBase64String(base64).build());
		} catch (Exception e) {
			test.addScreenCaptureFromBase64String(base64);
		}
	}

	private String captureScreenshotBase64() {
		String stored = TestBase.getScreenshotBase64();
		if (stored != null && !stored.isBlank()) {
			return stored;
		}

		AppiumDriver driver = TestBase.getDriver();
		if (driver == null) {
			return null;
		}

		return driver.getScreenshotAs(org.openqa.selenium.OutputType.BASE64);
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
}
