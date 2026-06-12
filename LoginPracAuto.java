package com.PracAutomation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPracAuto {
	WebDriver driver;
	public LoginPracAuto(WebDriver driver){
		this.driver=driver;
	}
	@FindBy(id ="username")
	WebElement username;
	
	@FindBy(id ="password")
	WebElement password;
	
	@FindBy(xpath ="//button[@id='submit']")
	WebElement submit;
	
	public void login_Easy(String uname, String pass) {
		username.sendKeys(uname);
		password.sendKeys(pass);
		submit.click();
	
	}
}
