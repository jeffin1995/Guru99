package com.guru99.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.guru99.base.BasePage;

public class EditCustomerPage extends BasePage {

    public EditCustomerPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(name = "cusid")
    WebElement customerIdField;
    
    @FindBy(name = "AccSubmit")
    WebElement submitButton;
    
    @FindBy(name = "sub")
    WebElement updateSubmitButton;
    
    @FindBy(name = "name")
    WebElement customerName;
    
    @FindBy(name = "gender")
    WebElement gender;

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
    
    
    
    public void enterCustomerId(String id) {
        customerIdField.sendKeys(id);
    }
    public void clickSubmit() {
    	submitButton.click();
    }
    
    public String getCustomerName() {
        return customerName.getAttribute("value");
    }
    
    public String getGender() {
        return gender.getAttribute("value");
    }

    public String getDateOfBirth() {
        return dateOfBirth.getAttribute("value");
    }

    public String getAddress() {
        return address.getAttribute("value");
    }

    public String getCity() {
        return city.getAttribute("value");
    }

    public String getState() {
        return state.getAttribute("value");
    }

    public String getPIN() {
        return pin.getAttribute("value");
    }

    public String getMobileNumber() {
        return mobileNumber.getAttribute("value");
    }

    public String getEmail() {
        return email.getAttribute("value");
    }
    public void updateAddress(String newAddress) {
        address.clear();
        address.sendKeys(newAddress);
    }

    public void updateCity(String newCity) {
        city.clear();
        city.sendKeys(newCity);
    }

    public void updateState(String newState) {
        state.clear();
        state.sendKeys(newState);
    }

    public void updatePIN(String newPIN) {
        pin.clear();
        pin.sendKeys(newPIN);
    }

    public void updateMobileNumber(String newMobile) {
        mobileNumber.clear();
        mobileNumber.sendKeys(newMobile);
    }

    public void updateEmail(String newEmail) {
        email.clear();
        email.sendKeys(newEmail);
    }

    public void clickUpdateSubmit() {
        updateSubmitButton.click();
    }
    
    
   
    }

