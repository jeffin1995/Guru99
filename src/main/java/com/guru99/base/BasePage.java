
package com.guru99.base;

import org.openqa.selenium.WebDriver;
import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import org.openqa.selenium.By;
import org.openqa.selenium.Alert;

public class BasePage {
	protected WebDriver driver;
	protected WebDriverWait wait;
	public BasePage(WebDriver driver) {
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	public void waitForElementVisible(By locator) {

	    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

	}
	public void waitForElementClickable(By locator) {

	    wait.until(ExpectedConditions.elementToBeClickable(locator));

	}
	public void waitForElementInvisible(By locator) {

	    wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));

	}
	public void click(By locator) {
		waitForElementClickable(locator);
		driver.findElement(locator).click();
		
	}
	public void sendKeys(By locator,String text) {
		waitForElementVisible(locator);
		driver.findElement(locator).clear();
		driver.findElement(locator).sendKeys(text);
	}
	public String getText(By locator) {
		return driver.findElement(locator).getText();
	}
	public boolean isDisplayed(By locator) {
		return driver.findElement(locator).isDisplayed();
	}
	public String handleAlert() {
		Alert alert=driver.switchTo().alert();
		String message=alert.getText();
		alert.accept();
		return message;
	}
	
}