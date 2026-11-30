package com.qa.util;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;

import com.qa.base.TestBase;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

public class ActionsUtils extends TestBase {

	public void scrollToText(String text) {
		getDriver().findElement(AppiumBy.androidUIAutomator(
				"new UiScrollable(new UiSelector()).scrollIntoView(text(\"" + text + "\"));"));
	}

//	public String getScreenshotPath(String testCaseName, AppiumDriver driver) throws IOException {
//		File source = driver.getScreenshotAs(OutputType.FILE);
//		File reportsDir = new File(System.getProperty("user.dir"), "reports");
//		reportsDir.mkdirs();
//		File destinationFile = new File(reportsDir, testCaseName + ".png");
//		FileUtils.copyFile(source, destinationFile);
//		return destinationFile.getAbsolutePath();
//	}

}
