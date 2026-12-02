package iframes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class iframe {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	        driver.get("https://www.letskodeit.com/practice");
	        Thread.sleep(1000);
//	        driver.switchTo().frame("courses-iframe");//id
	        
//	        driver.switchTo().frame("iframe-name");//name
//	        driver.switchTo().frame(0);//index
	        WebElement frame1 = driver.findElement(By.xpath("//iframe[@name='iframe-name']"));
	        driver.switchTo().frame(frame1); //webelement
	        System.out.println("Switched to the frame");

	        Thread.sleep(1000);
	    WebElement dd = driver.findElement(By.xpath("//select[@name='categories']"));

	    Select s = new Select(dd);
	    
	    
	    s.selectByIndex(3);
	    Thread.sleep(1000);
	    driver.switchTo().defaultContent(); //child frame to main page

//	    driver.switchTo().parentFrame();////child frame to immediate parent page
	    driver.findElement(By.id("benzradio")).click();
	    System.out.println("option is selected");
	    
	    driver.close();
	    		}

}
