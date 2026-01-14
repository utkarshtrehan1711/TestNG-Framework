package com.qa.pages;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.base.TestBase;

public class HomePage extends TestBase{

	
	
	@FindBy(xpath="//*[@id=\"top-header-menu\"]/div[2]/span[1]")
	WebElement userlabel;
	
	@FindBy(xpath="//a[@href=\"/contacts\"]")
	WebElement contactslink;
	
	@FindBy(xpath="//a[@href=\"/deals\"]")
	WebElement dealslink;
	
	@FindBy(xpath="//*[@id=\"main-nav\"]/div[3]/button/i")
	WebElement newcontact;


public HomePage() throws IOException {
	
	PageFactory.initElements(driver, this);
}

public String verifyhomepagetitle() {
	return driver.getTitle();
}

public ContactPage clickonContacts() throws IOException {
	contactslink.click();
	return new ContactPage();
}

public DealPage clickonDeals() throws IOException {
	dealslink.click();
	return new DealPage();
}

public void clickonnewContacts() throws IOException {
	Actions action=new Actions(driver);
	action.moveToElement(contactslink).build().perform();
	newcontact.click();
	
	
	
}
}
