package com.qa.pages;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.base.TestBase;

public class LoginPage extends TestBase
{

	
	@FindBy(name="email")
	WebElement username;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(xpath="//div[text()='Login']")
	WebElement loginbtn;
	
	@FindBy(xpath="//a[text()='Sign Up']")
	WebElement signup;
	@FindBy(xpath="//span[text()='Log In']")
	WebElement log;
	
	//Initialize
	
public LoginPage() throws IOException {
		
		PageFactory.initElements(driver, this);
	}

//actions

public String validateLoginTitle() {
	return driver.getTitle();
}

public HomePage login(String un, String pwd) throws IOException {
	log.click();
	username.sendKeys(un);
	password.sendKeys(pwd);
	loginbtn.click();
	return new HomePage();
	
}
public SignupPage Sign() throws IOException {
	signup.click();
	return new SignupPage();
}
}
