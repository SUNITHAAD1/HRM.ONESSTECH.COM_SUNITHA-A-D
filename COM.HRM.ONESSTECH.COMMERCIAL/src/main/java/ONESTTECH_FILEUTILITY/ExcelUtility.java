package ONESTTECH_FILEUTILITY;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public String getDataFromXL(String SheetName,int roww,int cell) throws IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/HRMTestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String data = wb.getSheet(SheetName).getRow(roww).getCell(cell).toString();
		return data;
	}

	public void writeDataintoXL(String SheetName,int roww,int cell,String value) throws IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/HRMTestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
	    wb.getSheet(SheetName).getRow(roww).createCell(cell).setCellValue(value);
		
		FileOutputStream fos=new FileOutputStream("./src/test/resources/TestScriptData.xlsx");
		wb.write(fos);
		
	}
	public void closeXL()throws IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/HRMTestScriptData.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
    
		wb.close();
	}
	
	public int getRowCount(String SheetName,int roww) throws IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/HRMTestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		  int rowCount = wb.getSheet(SheetName).getLastRowNum();
		  wb.close();
		  return rowCount;
		  
	}
	
	public int getColumnCount(String SheetName,int roww) throws IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/HRMTestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		  int rowCount = wb.getSheet(SheetName).getRow(roww).getLastCellNum();
		 wb.close();
		  return rowCount;
	}
	
	public void writeDataintoXL_createSheet(String SheetName,int roww,int cell,String value) throws IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/HRMTestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
	    wb.createSheet(SheetName).createRow(roww).createCell(cell).setCellValue(value);
		
		FileOutputStream fos=new FileOutputStream("./src/test/resources/TestScriptData.xlsx");
		wb.write(fos);
		
	}
	public void writeDataintoXL_createRow(String SheetName,int roww,int cell,String value) throws IOException
	{
		FileInputStream fis=new FileInputStream("./src/test/resources/HRMTestScriptData.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
	    wb.getSheet(SheetName).createRow(roww).createCell(cell).setCellValue(value);
		
		FileOutputStream fos=new FileOutputStream("./src/test/resources/TestScriptData.xlsx");
		wb.write(fos);
		
	}
	
}
