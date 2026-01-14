package com.qa.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.openqa.selenium.support.events.WebDriverListener;

import com.qa.listener.WebEventListener;
import com.qa.util.TestUtil;

public class TestBase {
	public  static WebDriver driver;
	public static Properties prop;
	
	public TestBase() throws IOException {
		 prop=new Properties();
		FileInputStream ip=new FileInputStream("C:\\Users\\bajaj\\eclipse-workspace\\CRMTEST\\src\\main\\java\\com\\qa\\config\\config.properties");
		prop.load(ip);
	}
	public static void initialization() {
	
		String browsername=prop.getProperty("browser");
		
		if(browsername.equals("chrome")) {
			driver=new ChromeDriver();
		}
		
		else {
			driver=new EdgeDriver();
		}
		WebDriverListener listener = new WebEventListener();

        driver = new EventFiringDecorator(listener).decorate(driver);
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TestUtil.page_load_timeout));
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TestUtil.implicitwait));
		
		driver.get(prop.getProperty("url"));
	}

}
