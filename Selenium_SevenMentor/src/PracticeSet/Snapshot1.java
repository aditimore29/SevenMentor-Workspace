package PracticeSet;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Snapshot1 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.letskodeit.com/practice");
		File templocation=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File desiredlocation=new File("C:\\Users\\HP\\OneDrive\\Pictures\\Screenshots");
		FileHandler.copy(templocation, desiredlocation);
		driver.close();
		
	}

}
