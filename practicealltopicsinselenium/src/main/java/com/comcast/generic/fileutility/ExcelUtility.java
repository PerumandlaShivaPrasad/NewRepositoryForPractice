package com.comcast.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
   public String getDataFromExcel(String sheet,int row,int col) throws EncryptedDocumentException, IOException {
	   FileInputStream file = new FileInputStream("./testdata/textScriptdata.xlsx");
	   Workbook wb = WorkbookFactory.create(file);
	   Sheet sh = wb.getSheet(sheet);
	   Row r = sh.getRow(row);
	   Cell c = r.getCell(col);
	   String data = c.getStringCellValue();
	   return data;
   }
   public void writeBackToExcel(String sheet, int row,int col,String value) throws EncryptedDocumentException, IOException {
	   FileInputStream file = new FileInputStream("./testdata/textScriptdata.xlsx");
	   Workbook wb = WorkbookFactory.create(file);
	   Sheet sh = wb.getSheet(sheet);
	   Row r = sh.getRow(row);
	   Cell c = r.getCell(col);
	   if(c==null) {
		   c = r.createCell(col);
	   }else {
		   c.setBlank();
	   }
	   c.setCellValue(value);
	  FileOutputStream fie = new FileOutputStream("./testdata/textScriptdata.xlsx");
	  wb.write(fie);
	  wb.close();
   }
}
