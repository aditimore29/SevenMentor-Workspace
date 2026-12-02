package NeoStoxUtility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.io.FileHandler;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class utility {
	public static String readDataFromExcel(int row,int cell) throws EncryptedDocumentException, IOException {
		File myfile= new File("C:\\\\\\\\Users\\\\\\\\HP\\\\\\\\OneDrive\\\\\\\\Documents\\\\\\\\Seven Mentor\\\\\\\\Selenium\\\\\\\\ExcelForPractice.xlsx");
		Sheet sheet6 = WorkbookFactory.create(myfile).getSheet("Sheet6");
		 Cell value = sheet6.getRow(row).getCell(cell);
		 switch (value.getCellType()) {
	        case STRING:
	            return value.getStringCellValue();
	        case NUMERIC:
	            // Convert numeric to string safely
	            return String.valueOf((long)value.getNumericCellValue());
	        case BOOLEAN:
	            return String.valueOf(value.getBooleanCellValue());
	        default:
	            return "";
	    }
		
	}
	
	
	public static String readDataFromPropertyFile(String Key) throws IOException {
		Properties prop=new Properties();
		try(FileInputStream file=new FileInputStream("C:\\\\Users\\\\HP\\\\eclipse-workspace\\\\Sevenmentor_TestNG\\\\src\\\\NeoStoxUtility\\\\NeoStoxPropertyFile.properties")){
		prop.load(file);
		}
		return prop.getProperty(Key);
		
		
	}
	public static void implicitWait(int time,WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(time));
	}
	
	public static void takeScreenshot(WebDriver driver,String fileName) throws IOException {
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest = new File("C:\\\\Users\\\\HP\\\\OneDrive\\\\Pictures\\\\Neostox1.jpg");
		FileHandler.copy(src,dest);
	}
}
