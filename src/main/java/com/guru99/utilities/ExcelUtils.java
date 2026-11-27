
package com.guru99.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils{
	
	public static String[][] getSheetData(String filePath, String SheetName){
		try {
			FileInputStream fis =new FileInputStream(filePath);
			 Workbook workbook = WorkbookFactory.create(fis);
			 Sheet sheet=workbook.getSheet(SheetName);
			 
			 int rowCount = sheet.getPhysicalNumberOfRows();

			 int columnCount = sheet.getRow(0).getPhysicalNumberOfCells();
			 
			 String[][] data = new String[rowCount-1][columnCount];
			 
			 for (int i = 1; i < rowCount; i++) {

				    Row row = sheet.getRow(i);

				    for (int j = 0; j < columnCount; j++) {

				        Cell cell = row.getCell(j);

				        data[i-1][j] = cell.toString();

				    }
				}
			 workbook.close();
			 fis.close();
			 return data;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}