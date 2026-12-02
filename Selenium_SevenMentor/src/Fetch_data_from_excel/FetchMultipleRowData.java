package Fetch_data_from_excel;

import java.io.File;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchMultipleRowData {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub

		File f=new File("C:\\\\Users\\\\HP\\\\OneDrive\\\\Documents\\\\Seven Mentor\\\\Selenium\\\\ExcelForPractice.xlsx");
		Sheet sheet2 = WorkbookFactory.create(f).getSheet("Sheet2");
		for(int i=0;i<=21;i++) {
			System.out.println(sheet2.getRow(i).getCell(0).getNumericCellValue());
		}
	}

}
