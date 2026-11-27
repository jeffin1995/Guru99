package com.guru99.utilities;
import com.guru99.utilities.ExcelUtils;

public class TestDataReader {
	private static final String EXCEL_PATH = "testdata/bank_data.xlsx";

	private static final String SHEET_NAME = "CustomerData";
	
	public static String[][] getCustomerData() {

	    return ExcelUtils.getSheetData(EXCEL_PATH, SHEET_NAME);

	}
}

    