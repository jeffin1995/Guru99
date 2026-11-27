
package com.guru99.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.guru99.base.BasePage;

public class NewAccountPage extends BasePage {

    @FindBy(name = "cusid")
    WebElement customerIdField;

    @FindBy(name = "selaccount")
    WebElement accountTypeDropdown;

    @FindBy(name = "inideposit")
    WebElement initialDepositField;

    @FindBy(name = "button2")
    WebElement submitButton;

    @FindBy(xpath = "//td[text()='Account ID']/following-sibling::td")
    WebElement accountId;

    public NewAccountPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void enterCustomerId(String customerId) {
        customerIdField.sendKeys(customerId);
    }

    public void selectAccountType(String accountType) {
        Select select = new Select(accountTypeDropdown);
        select.selectByVisibleText(accountType);
    }

    public void enterInitialDeposit(String deposit) {
        initialDepositField.sendKeys(deposit);
    }

    public void clickSubmit() {
        submitButton.click();
    }

    public String getAccountId() {
        waitForElementVisible(
            By.xpath("//td[text()='Account ID']/following-sibling::td")
        );
        return accountId.getText();
    }
}
