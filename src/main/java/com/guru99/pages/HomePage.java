package com.guru99.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.guru99.base.BasePage;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver,this);
	}
	
	@FindBy( className = "heading3")
	WebElement welcomeMessage;
	
	
	
	public void clickNewCustomer() {
	    newCustomerLink.click();
	}
	
	public String welcomeMessageVerification() {
		return welcomeMessage.getText();
	}
	@FindBy(linkText = "New Customer")
	WebElement newCustomerLink;
	
	public void clickEditCustomer() {
	    driver.findElement(By.linkText("Edit Customer")).click();
	}
	
	public void clickNewAccount() {
	    driver.findElement(By.linkText("New Account")).click();
	}

	
	
	
	
	
	}
