package com.qa.TestCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.base.TestBase;
import com.qa.pages.ContactPage;
import com.qa.pages.DealPage;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;
import com.qa.pages.SignupPage;

public class HomePageTest extends TestBase {
	LoginPage loginpage;
	HomePage homepage;
	SignupPage signup;
	ContactPage contact;
	DealPage deal;
	public HomePageTest() throws IOException {
	
		super();
	}
	
	@BeforeMethod
	public void setup() throws IOException {
		initialization();
		 loginpage=new LoginPage();
		 homepage=loginpage.login(prop.getProperty("username"), prop.getProperty("password"));
			
	}
	@Test (priority=1)
	public void verifyhomepagetitleTest() {
		String title=homepage.verifyhomepagetitle();
		Assert.assertEquals(title, "Utkarsh Trehan");
	}
	
	@Test(priority=2)
	public void clickonContacts() throws IOException {
		contact=homepage.clickonContacts();
	}
	
	@Test(priority=3)
	public void clickonDeals() throws IOException {
		deal=homepage.clickonDeals();
	}
	
	@AfterMethod
	public void tearUp() {
		driver.quit();
	}


}
