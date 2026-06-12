package com.PracAuto.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Helper.BrowserFactory;
import com.PracAutomation.LoginPracAuto;

public class ExecuteLoginPage {
	@Test
	public void CheckValidateUser() {
		WebDriver driver=BrowserFactory.BrowserOptions("chrome","https://practicetestautomation.com/practice-test-login/");
		LoginPracAuto login  = PageFactory.initElements(driver, LoginPracAuto.class);
		login.login_Easy("student", "Password123");
	}
}
