package Selenium_Basic;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import net.bytebuddy.utility.RandomString;

public class Snapshot1 {

    public static void main(String[] args) throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        driver.get("https://www.letskodeit.com/practice");
        
        
        String RndStr = RandomString.make(4);
        File Temp = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

        System.out.println(Temp);
        
        File DesiredLoc = new File("C:\\Users\\HP\\OneDrive\\Pictures\\Screenshots\\img"+RndStr+".png");
        
        FileHandler.copy(Temp, DesiredLoc);
        
        driver.get("https://discoveryplus.in/");
        
        
        File Temp1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

        
        
        File DesiredLoc1 = new File("C:\\Users\\HP\\OneDrive\\Pictures\\Screenshots\\img"+RndStr+".png");
        
        FileHandler.copy(Temp1, DesiredLoc1);
    }

}
