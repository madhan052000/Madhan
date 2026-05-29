package com.omrbranch.day2;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;


import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class OmrExcel {
     public void userDetails() throws IOException {
    	 File f=new File("C:\\Users\\THIS PC\\eclipse-workspace\\FrameWork\\Excel Sheets\\User Details.xlsx");
    	 FileInputStream fileinputstream = new FileInputStream(f);
    	 Workbook wb= new XSSFWorkbook(fileinputstream);
    	 Sheet sheet = wb.getSheet("SignUp Deatails");
    	 //iterate the Rows
    	 for (int m=0;m<sheet.getPhysicalNumberOfRows();m++) {
    		 Row row = sheet.getRow(m);
    		 //iterate the cells
    		 for(int n=0;n<row.getPhysicalNumberOfCells();n++) {
    			 Cell cell = row.getCell(n);
    	 DataFormatter dataform = new DataFormatter();
    	 String value = dataform.formatCellValue(cell);
    	 System.out.println(value);
    	  }
     }
    }
     public static void main(String[] args) throws IOException {
		OmrExcel oe=new OmrExcel();
		oe.userDetails();
	}
}
