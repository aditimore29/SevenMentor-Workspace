package src;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class NeostoxTestClass 
{
    WebDriver driver;
    NeoSoftLoginPage login;
    File myfile;
    Sheet sheet6;
    @BeforeClass
    public void setup() throws EncryptedDocumentException, IOException {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        myfile = new File("C:\\\\Users\\\\HP\\\\OneDrive\\\\Documents\\\\Seven Mentor\\\\Selenium\\\\ExcelForPractice.xlsx");
        sheet6 = WorkbookFactory.create(myfile).getSheet("Sheet6");
        driver.get("https://neostox.com/account/sign-in");
       
    }

}