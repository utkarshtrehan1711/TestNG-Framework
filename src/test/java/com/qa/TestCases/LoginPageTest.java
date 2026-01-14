
package com.qa.TestCases;

import com.qa.base.TestBase;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;
import com.qa.pages.SignupPage;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginPageTest extends TestBase {
	LoginPage loginpage;
	HomePage homepage;
	SignupPage signup;
	
	public LoginPageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}

	@BeforeMethod
	public void setup() throws IOException {
		initialization();
		 loginpage=new LoginPage();
		 
	}
	@Test (priority=1)
	public void loginPageTitletest() {
		String title=loginpage.validateLoginTitle();
		Assert.assertEquals(title, "#1 Free CRM Business Software - Free Forever");
	}
	
	@Test (priority=2)
	public void loginTest() throws IOException {
		homepage=loginpage.login(prop.getProperty("username"), prop.getProperty("password"));
	}
	
	@Test(priority=3)
	public void Signuptest() throws IOException {
		signup=loginpage.Sign();
	}
	
	@AfterMethod
	public void tearUp() {
		driver.quit();
	}

}
