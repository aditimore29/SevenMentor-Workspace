package Fetch_data_from_excel;

import java.io.File;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchSingleCellData {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		File f=new File("C:\\Users\\HP\\OneDrive\\Documents\\Seven Mentor\\Selenium\\ExcelForPractice.xlsx");
		Sheet sheet1 = WorkbookFactory.create(f).getSheet("Sheet1");
		
		System.out.println(sheet1.getRow(0).getCell(0).getStringCellValue());
		
		System.out.println(sheet1.getRow(1).getCell(0).getNumericCellValue());
		
		System.out.println(sheet1.getRow(2).getCell(0).getBooleanCellValue());
	}

}
