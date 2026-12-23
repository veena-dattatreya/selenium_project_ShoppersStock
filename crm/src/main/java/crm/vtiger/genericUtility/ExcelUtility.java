package crm.vtiger.genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;

public class ExcelUtility {


	public String excelData(String sheetname,int r,int c) throws EncryptedDocumentException, IOException 
	{
	  FileInputStream fis=new FileInputStream(IPathConstant.excel);
	       Workbook wb = WorkbookFactory.create(fis);
	      Sheet sh = wb.getSheet(sheetname);
	           Row row = sh.getRow(r);
	          Cell cel = row.getCell(c);
	         return cel.getStringCellValue();
	}
	
	@DataProvider
	public Object[][] getexceldata(String sheetname) throws Throwable
	{
		FileInputStream fis=new FileInputStream(IPathConstant.excel);
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet(sheetname);
		int rownum= sh.getLastRowNum();
		Row row = sh.getRow(rownum);

		Object[][] objArr=new Object[rownum][2];
		for(int i=0;i<rownum;i++)
		{
			objArr[i][0]=excelData(sheetname, i+1,0);//i+1 to avoid header
			objArr[i][1]=excelData(sheetname,i+1,1);
		}
		return objArr;
		
	}
	
}
	
