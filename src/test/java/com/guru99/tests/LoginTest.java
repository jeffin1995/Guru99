package com.guru99.tests;
import org.testng.annotations.Test;
import org.testng.Assert;

import com.guru99.base.BaseTest;
import com.guru99.dataproviders.TestDataProvider;
import com.guru99.pages.LoginPage;
import com.guru99.pages.HomePage;

public class LoginTest extends BaseTest {
	
	@Test(dataProvider = "loginData",
		      dataProviderClass = TestDataProvider.class)
	public void verifyValidLogin(String username, String password) {

	    LoginPage loginPage = new LoginPage(driver);

	    loginPage.login(username, password);

	    HomePage homepage = new HomePage(driver);

	    String message = homepage.welcomeMessageVerification();
	    System.out.println(message);

	    Assert.assertEquals(message,
	            "Welcome To Manager's Page of Guru99 Bank");
	}
	@Test
	public void verifyInvalidLogin() {
		 LoginPage loginPage = new LoginPage(driver);

		 loginPage.login("invalid", "invalid");
		 String alertMessage=loginPage.getAlertMessage();
		 Assert.assertEquals(alertMessage,
		            "User or Password is not valid");
		 

		
	}
	@Test
	public void verifyEmptyLogin() {

	    LoginPage loginPage = new LoginPage(driver);

	    loginPage.login("", "");

	    String alertMessage = loginPage.getAlertMessage();

	    Assert.assertEquals(alertMessage, "User or Password is not valid");
	}
	

}
