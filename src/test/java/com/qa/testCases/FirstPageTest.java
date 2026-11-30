package com.qa.testCases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.qa.base.TestBase;
import com.qa.pages.FormPage;

public class FirstPageTest extends TestBase {

	FormPage formPage;

	@BeforeMethod
	@Parameters({"platform", "deviceName", "port"})
	public void initiation(@Optional("Android") String platform, @Optional("a8b51605") String deviceName, @Optional("4723")String port) {
		setUp(platform, deviceName, port);
		formPage = new FormPage();
	}
	
	@Test
	public void FillForm() throws InterruptedException {
		
		formPage.setNameField("Seema");
		formPage.setGender("female");
		formPage.putAppInBackground();
		formPage.submitForm();
	}

}
