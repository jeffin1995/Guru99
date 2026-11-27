package com.guru99.dataproviders;

import org.testng.annotations.DataProvider;

import com.guru99.utilities.TestDataReader;

public class TestDataProvider {

    @DataProvider(name = "customerData")
    public static Object[][] getCustomerData() {

        return TestDataReader.getCustomerData();

    }
    
    @DataProvider(name = "loginData")
    public static Object[][] getLoginData() {

        String[][] data = TestDataReader.getCustomerData();

        Object[][] loginData = new Object[data.length][2];

        for (int i = 0; i < data.length; i++) {
            loginData[i][0] = data[i][0]; // Username
            loginData[i][1] = data[i][1]; // Password
        }

        return loginData;
    }
}