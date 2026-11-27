package com.guru99.tests;


import org.testng.annotations.Test;

import com.guru99.base.BaseTest;
import com.guru99.pages.LoginPage;
import com.guru99.pages.HomePage;
import com.guru99.pages.NewCustomerPage;
import com.guru99.dataproviders.TestDataProvider;

public class CustomerTest extends BaseTest {
	public static String customerId;
	
	@Test(dataProvider = "customerData",
		      dataProviderClass = TestDataProvider.class)
		public void verifyNewCustomer(
		        String username,
		        String password,
		        String customerName,
		        String dob,
		        String address,
		        String city,
		        String state,
		        String pin,
		        String mobile,
		        String email,
		        String customerPassword,
		        String accountType,
		        String initialDeposit) {
		
	
		
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login(username, password);
		
		HomePage homePage = new HomePage(driver);
		homePage.clickNewCustomer();
		
		NewCustomerPage customerPage = new NewCustomerPage(driver);
		
		
		
		customerPage.fillCustomerForm(
			    customerName,
			   dob,
			    address,
			    city,
			    state,
			    pin,
			    mobile,
			    email,
			    customerPassword
			);
		

		
		
		

		customerPage.clickSubmit();
		
		customerId = customerPage.getCustomerId();

		System.out.println("Generated Customer ID: " + customerId);
		

		    

		}
	

}
