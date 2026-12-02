package OrangHrmPrac;

import java.io.File;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class OrangaeHrmMainClass {
	
		WebDriver driver ;
		OrangeDashboard dash ;
		OrangeLoginPage signIn;
	    File  myfile;
	    Sheet sheet5;
	    
	    @BeforeClass
	    public void OpenUrl() throws EncryptedDocumentException, IOException, InterruptedException {
	 driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	        Thread.sleep(5000);

	    }
	    
	    @Test
	    public void ValidateUserName() throws InterruptedException
	    {
	          String ExpUsername = sheet5.getRow(0).getCell(0).getStringCellValue();
	         dash = new OrangeDashboard(driver);
	          Thread.sleep(5000);
	          dash.ValidateUsename(ExpUsername);
	    }
 
}
