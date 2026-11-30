package com.qa.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.qa.base.TestBase;
import com.qa.util.ActionsUtils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class FormPage extends TestBase{
	
	public AppiumDriver driver;
	
	public FormPage() {
		this.driver = getDriver();
		if (this.driver == null) {
			throw new IllegalStateException("Appium driver is not started. Create FormPage after TestBase.setUp().");
		}
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
	private WebElement nameField;
	
	@AndroidFindBy(xpath="//android.widget.RadioButton[@text='Female']")
	private WebElement femaleOption;
	
	@AndroidFindBy(xpath="//android.widget.RadioButton[@text='Male']")
	private WebElement maleOption;
	
	@AndroidFindBy(id = "android:id/text1")
	private WebElement countrySelection;
	
	@AndroidFindBy(id = "com.androidsample.generalstore:id/btnLetsShop")
	private WebElement shopButton;
	
	@AndroidFindBy(accessibility = "Media")
	private WebElement MediaOption;
	
	public void setNameField(String name)
	{
		nameField.sendKeys(name);
		if (driver instanceof AndroidDriver) {
		    ((AndroidDriver) driver).hideKeyboard();
		}
		
	}
	
	public void setGender(String gender)
	{
		if (gender.contains("female"))
			femaleOption.click();
		else
			maleOption.click();
			
	}
	
public void setCountrySelection(String countryName)
	
	{
		countrySelection.click();
		new ActionsUtils().scrollToText(countryName);
		driver.findElement(By.xpath("//android.widget.TextView[@text='"+countryName+"']")).click();
		
	}
	
	public void submitForm()
	{
		shopButton.click();	
	}

	public void putAppInBackground() throws InterruptedException {
		
		if (driver instanceof AndroidDriver) {
		    ((AndroidDriver) driver).runAppInBackground(Duration.ofSeconds(5));
		    ((InteractsWithApps) driver).activateApp("io.appium.android.apis");
		    MediaOption.click();
		    Thread.sleep(2000);
		    ((AndroidDriver) driver).terminateApp("io.appium.android.apis");
		}
		
		((InteractsWithApps) driver).activateApp("com.androidsample.generalstore");
		
		Thread.sleep(2000);
	}
	

}
