package Fetch_data_from_excel;

import java.io.File;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchMultiTypeData {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		File f=new File("C:\\\\Users\\\\HP\\\\OneDrive\\\\Documents\\\\Seven Mentor\\\\Selenium\\\\ExcelForPractice.xlsx");
		Sheet sheet4 = WorkbookFactory.create(f).getSheet("Sheet4");
//		for(int i=0;i<=sheet4.getLastRowNum();i++) {
//			for(int j=0;j<=sheet4.getRow(i).getLastCellNum();j++) {
//				Cell cell = sheet4.getRow(i).getCell(j);
//				if(cell!=null) {
//					if(cell.getCellType()==CellType.STRING) {
//						System.out.print(cell.getStringCellValue()+ " ");
//					} else if(cell.getCellType()==CellType.NUMERIC) {
//						System.out.print(cell.getNumericCellValue()+" ");
//					} else if(cell.getCellType()==CellType.BOOLEAN) {
//						System.out.println(cell.getBooleanCellValue());
//					} else {
//                        System.out.print("UNKNOWN ");
//                    }
//					
//				}
//
//			}
//			System.out.println();
//		}
		
		for(int i=0;i<=2;i++) {
			for(int j=0;j<=2;j++) {
				CellType cell = sheet4.getRow(i).getCell(j).getCellType();
//				System.out.println(cell);
				if(cell==CellType.STRING) {
					System.out.print(sheet4.getRow(i).getCell(j).getStringCellValue()+" ");
				} else if(cell==CellType.NUMERIC) {
					System.out.print(sheet4.getRow(i).getCell(j).getNumericCellValue()+" ");
				} else if(cell==CellType.BOOLEAN) {
					System.out.print(sheet4.getRow(i).getCell(j).getBooleanCellValue()+ " ");
				}
			}
			System.out.println();
		}
	}

}
