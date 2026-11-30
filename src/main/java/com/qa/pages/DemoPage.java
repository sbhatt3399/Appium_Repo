package com.qa.pages;

import org.openqa.selenium.support.PageFactory;

import com.qa.base.TestBase;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class DemoPage extends TestBase{
	
public AppiumDriver driver;
	
	public DemoPage() {
		this.driver = getDriver();
		if (this.driver == null) {
			throw new IllegalStateException("Appium driver is not started. Create FormPage after TestBase.setUp().");
		}
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}

}
