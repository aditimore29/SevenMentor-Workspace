package OrangeHRM_Utility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class OrangeHRM_Utility {
  
	public static String ReadDataFromExcel() throws EncryptedDocumentException, IOException {
		File file=new File("C:\\Users\\HP\\OneDrive\\Documents\\Seven Mentor\\Selenium\\ExcelForPractice.xlsx");
		Sheet sheet7=WorkbookFactory.create(file).getSheet("Sheet7");
		sheet7.getRow(0).getCell(0);
		return null;
		
	}
	
	public static void ImplicityWait(int time, WebDriver driver) {
		
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(time));
		
	}
	
	public static void TakeScreenshot(WebDriver driver, String Filename) throws IOException {
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File desc = new File("C:\\Users\\HP\\OneDrive\\Pictures\\OrangeHRM.jpg");
		FileHandler.copy(src, desc);
	}
}
