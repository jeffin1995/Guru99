package com.guru99.dataproviders;

import org.testng.annotations.Test;
import com.guru99.dataproviders.TestDataProvider;

public class DataProviderCheck {

    @Test(dataProvider = "customerData",
          dataProviderClass = TestDataProvider.class)
    public void checkCustomerData(String[] customer) {

        System.out.println("DOB received from Excel: " + customer[3]);

    }
}