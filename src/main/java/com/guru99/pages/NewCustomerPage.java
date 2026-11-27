package com.guru99.pages;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.guru99.base.BasePage;

public class NewCustomerPage extends BasePage {
	public NewCustomerPage(WebDriver driver) {
	    super(driver);
	    PageFactory.initElements(driver, this);
	}
	
	
	
	@FindBy(name = "name")
	WebElement customerName;
	
	@FindBy(xpath = "//input[@name='rad1' and @value='f']")
	WebElement femaleGender;
	
	@FindBy(name = "dob")
	WebElement dateOfBirth;
	
	@FindBy(name = "addr")
	WebElement address;
	
	@FindBy(name = "city")
	WebElement city;
	
	@FindBy(name = "state")
	WebElement state;
	
	@FindBy(name = "pinno")
	WebElement pin;
	
	@FindBy(name = "telephoneno")
	WebElement mobileNumber;
	
	@FindBy(name = "emailid")
	WebElement email;
	
	@FindBy(xpath = "//input[@type='password']")
	WebElement customerPassword;
	
	@FindBy(css = "input[type='submit']")
	WebElement submitButton;
	
	@FindBy(xpath = "//td[text()='Customer ID']/following-sibling::td")
	WebElement customerId;
	
	
	
	
	public void enterCustomerName(String name) {
	    customerName.sendKeys(name);
	}
	
	public void selectFemaleGender() {

	    if (!femaleGender.isSelected()) {
	        femaleGender.click();
	    }
	}
	
	public void enterDateOfBirth(String dob) {

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    js.executeScript(
	        "arguments[0].value = arguments[1];" +
	        "validatedob();",
	        dateOfBirth,
	        dob
	    );
	}
	
	public void enterAddress(String addressText) {
	    address.sendKeys(addressText);
	}
	
	public void enterCity(String cityName) {
	    city.sendKeys(cityName);
	}
	
	public void enterState(String stateName) {
	    state.sendKeys(stateName);
	}
	
	public void enterPIN(String pinNumber) {
	    pin.sendKeys(pinNumber);
	}
	
	public void enterMobileNumber(String mobile) {
	    mobileNumber.sendKeys(mobile);
	}
	
	public void enterEmail(String emailAddress) {
	    email.sendKeys(emailAddress);
	}
	
	public void enterCustomerPassword(String password) {
	    customerPassword.sendKeys(password);
	}
	
	public void clickSubmit() {
	    submitButton.click();
	}
	
	public void fillCustomerForm(String name, String dob,
	        String addressText, String cityName, String stateName,
	        String pinNumber, String mobile, String emailAddress,
	        String password) {

	    enterCustomerName(name);
	    selectFemaleGender();
	    enterDateOfBirth(dob);
	    enterAddress(addressText);
	    enterCity(cityName);
	    enterState(stateName);
	    enterPIN(pinNumber);
	    enterMobileNumber(mobile);
	    enterEmail(emailAddress);
	    enterCustomerPassword(password);
	}
	
	public String getFormAlertMessage() {
	    return handleAlert();
	}
	
	public String getCustomerId() {
	    return customerId.getText();
	}
	
	
	
}
