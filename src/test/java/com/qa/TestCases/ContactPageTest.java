package com.qa.TestCases;

import java.io.IOException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.qa.base.TestBase;
import com.qa.pages.ContactPage;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;
import com.qa.pages.SignupPage;

public class ContactPageTest extends TestBase {
	LoginPage loginpage;
	HomePage homepage;
	SignupPage signup;
	ContactPage contact;


	public ContactPageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@BeforeMethod
	public void setup() throws IOException {
		initialization();
		 loginpage=new LoginPage();
		 homepage=loginpage.login(prop.getProperty("username"), prop.getProperty("password"));
		 contact=homepage.clickonContacts();
			
	}
	
	@Test
	public void createnewcontacttest() throws IOException {
		homepage.clickonnewContacts();
		contact.createnewcontact("Lead", "Uttu", "Treh");
		
	}
	@AfterMethod
	public void tearUp() {
		driver.quit();
	}
}
