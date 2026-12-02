package Selenium_Basic;

import java.io.File;
import java.io.IOException;
import java.util.Random;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import net.bytebuddy.utility.RandomString;

public class Snapshots {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.letskodeit.com/practice");
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		System.out.println(src);
		File des=new File("C:\\Users\\HP\\OneDrive\\Pictures\\seleniumSS\\img.png");
		FileHandler.copy(src, des);
		
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_1cfjttkdmt_e&adgrpid=155259812393&hvpone=&hvptwo=&hvadid=815461302959&hvpos=&hvnetw=g&hvrand=9548436326962865940&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9301354&hvtargid=kwd-28878962&hydadcr=14456_2462833&mcid=9a24b2727fd13af3a54e09c2980b9b82&hvocijid=9548436326962865940--&hvexpln=nav&gad_source=1");
		Thread.sleep(1000);
		File src1 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File des1=new File("C:\\\\Users\\\\HP\\\\OneDrive\\\\Pictures\\\\seleniumSS\\\\img1.png");
		FileHandler .copy(src1, des1);
		
		
		driver.get("https://www.flipkart.com/");
		Thread.sleep(1000);
		File src2 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File des2=new File("C:\\\\Users\\\\HP\\\\OneDrive\\\\Pictures\\\\seleniumSS\\\\flipkard.png");
		FileHandler.copy(src2, des2);
		
		driver.get("https://www.meesho.com/");
		Thread.sleep(1000);
		String randst = RandomString.make(4);
		File src3 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File des3=new File("C:\\\\Users\\\\HP\\\\OneDrive\\\\Pictures\\\\seleniumSS\\\\meesho"+randst+".png");
		FileHandler.copy(src3, des3);
		
		
		driver.get("https://www.facebook.com/login.php");
		String randstr = RandomString.make(4);//making random string upto length 4 
		File src4 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File des4 = new File("C:\\\\Users\\\\HP\\\\OneDrive\\\\Pictures\\\\seleniumSS\\\\facebook"+randstr+".png");
			FileHandler.copy(src4, des4);
			
			
			driver.get("https://in.bookmyshow.com/movies/kochi/stree-2-sarkate-ka-aatank/ET00364249");
			Thread.sleep(1000);
			String rands = RandomString.make(4);
			File src5 = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			File des5 = new File("C:\\\\Users\\\\HP\\\\OneDrive\\\\Pictures\\\\seleniumSS\\\\bookmyshow"+rands+".png");
		driver.close();

	}

}
