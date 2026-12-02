package Fetch_data_from_excel;

import java.io.File;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchMultiCellRowData {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		File f=new File("C:\\\\Users\\\\HP\\\\OneDrive\\\\Documents\\\\Seven Mentor\\\\Selenium\\\\ExcelForPractice.xlsx");
		Sheet sheet3 = WorkbookFactory.create(f).getSheet("Sheet3");
		for(int i=0;i<2;i++) {
			for(int j=0;j<=2;j++) {
				System.out.print(sheet3.getRow(i).getCell(j).getStringCellValue()+ " ");
				
			}
			System.out.println();
		}
	}

}
