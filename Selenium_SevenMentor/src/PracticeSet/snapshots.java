package PracticeSet;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import net.bytebuddy.utility.RandomString;

public class snapshots {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		File Tmp = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		System.out.println(Tmp);

		File deslocation = new File("C:\\Users\\HP\\OneDrive\\Pictures\\seleniumSS\\amazonPrime.jpg");
		FileHandler.copy(Tmp, deslocation);
		
		driver.get("https://tasty.co/recipe/pizza-dough");
		Thread.sleep(3000);
		
		String randstr = RandomString.make(5);
		
		File tmp1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File descloc = new File("C:\\Users\\HP\\OneDrive\\Pictures\\seleniumSS\\piizza" +randstr+".jpg");
		FileHandler.copy(tmp1, descloc);
		
		driver.get("https://www.meesho.com/");
		Thread.sleep(3000);
		File tmp2 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String rndstr = RandomString.make(3);
		File descloc1 = new File("C:\\Users\\HP\\OneDrive\\Pictures\\seleniumSS\\mesho"+rndstr+".jpg");
		FileHandler.copy(tmp2, descloc1);
		
		driver.close();

	}

}
