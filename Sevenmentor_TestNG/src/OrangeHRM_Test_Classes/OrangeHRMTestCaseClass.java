package OrangeHRM_Test_Classes;

import java.io.File;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;


import OrangeHRM_Utility.OrangeHRM_Base;
import SeleniumPOMFramework.OrangeDashboard;
import SeleniumPOMFramework.OrangeLoginPage;

public class OrangeHRMTestCaseClass {
	
	@BeforeClass
	public static void LaunchBrowser() {
		OrangeHRM_Base.launchBrowser();
	
	}
	
		
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	Thread.sleep(2000);
	
	
	File f=new File("C:\\Users\\HP\\OneDrive\\Documents\\Seven Mentor\\Selenium\\ExcelForPractice.xlsx");
	Sheet sheet5 = WorkbookFactory.create(f).getSheet("Sheet5");
	String Username = sheet5.getRow(0).getCell(0).getStringCellValue();
	String password = sheet5.getRow(1).getCell(0).getStringCellValue();
	OrangeLoginPage login=new OrangeLoginPage(driver);
	login.EnterUsername(Username);
	login.EnterPassword(password);
	login.ClickOnLoginButton();
	
	
	
	OrangeDashboard dashboard = new OrangeDashboard(driver);
	dashboard.ClickonDropdown();
	dashboard.ClickOnLogOutButton();
	
	driver.close();
	}
}
