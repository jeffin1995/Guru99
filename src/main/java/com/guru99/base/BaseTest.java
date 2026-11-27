package com.guru99.base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import com.guru99.utilities.ConfigReader;

public class BaseTest{
	protected WebDriver driver;
	
	public WebDriver getDriver() {
	    return driver;
	}

	
	@BeforeMethod
	public void setUp() {
		
		String browser=ConfigReader.getProperty("browser");
		String url=ConfigReader.getProperty("url");
		
		    if (browser.equalsIgnoreCase("chrome")) {
		        driver = new ChromeDriver();
		    }
		    else if (browser.equalsIgnoreCase("firefox")) {
		        driver = new FirefoxDriver();
		    }
		    else if (browser.equalsIgnoreCase("edge")) {
		        driver = new EdgeDriver();
		    }
		    else {
		        throw new IllegalArgumentException("Invalid browser: " + browser);
		    }

		    driver.manage().window().maximize();
		    driver.get(url);
		}
		
		
	
	
	@AfterMethod
	public void tearDown() {
		 if (driver != null) {
		       driver.quit();
		    }
		 
}
}	

