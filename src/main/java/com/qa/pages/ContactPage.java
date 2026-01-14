package com.qa.pages;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.qa.base.TestBase;

public class ContactPage extends TestBase {
	
	@FindBy(xpath="//input[@name=\"first_name\"]")
	WebElement firstname;
	
	@FindBy(xpath="//input[@name=\"last_name\"]")
	WebElement lastname;
	
	@FindBy(xpath="//*[@id=\"dashboard-toolbar\"]/div[2]/div/button[2]")
	WebElement button;

	public ContactPage() throws IOException {
		
		PageFactory.initElements(driver, this);
	}
	
	public void createnewcontact(String title, String fname, String lname) {
		firstname.sendKeys(fname);
		lastname.sendKeys(lname);
		//driver.findElement(By.xpath("//div[@role=\"listbox\" and @name=\"category\"]"));
		//driver.findElement(By.xpath(lname))
		button.click();
		
	}

}
