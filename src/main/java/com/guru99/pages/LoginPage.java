package com.guru99.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.guru99.base.BasePage;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver,this);
		
		
	}
	
	@FindBy(name="uid")
	WebElement username;
	
	@FindBy(name="password")
	WebElement password;
	
	@FindBy(name="btnLogin")
	WebElement loginButton;
	
	
	public void login(String user,String pass) {
		username.sendKeys(user);
		password.sendKeys(pass);
		loginButton.click();
	}
	

    public String getAlertMessage() {
    	return handleAlert();
    }
	
	
	
	
	
	
	

}
