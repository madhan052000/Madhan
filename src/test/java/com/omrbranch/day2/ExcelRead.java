package com.omrbranch.day2;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class ExcelRead {
	public void excel() throws IOException {
	
		File f=new File("C:\\Users\\THIS PC\\eclipse-workspace\\FrameWork\\Excel Sheets\\Test Data.xlsx");
		File f1=new File("C:\\Users\\THIS PC\\eclipse-workspace\\FrameWork\\Excel Sheets\\Test Data1.xlsx");
		FileInputStream fileinput=new FileInputStream(f);
		Workbook workbook =new XSSFWorkbook(fileinput);
		Sheet sheet = workbook.getSheet("Employee Details");
		Row row = sheet.createRow(8);
		Cell cell = row.createCell(2);
		cell.setCellValue("maddy");
		FileOutputStream fo=new FileOutputStream(f1);
		workbook.write(fo);

	}
	
public static void main(String[] args) throws IOException {
	ExcelRead xl=new ExcelRead();
	xl.excel();
	System.out.println("Done");
}
}
