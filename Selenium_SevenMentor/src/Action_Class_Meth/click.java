package Action_Class_Meth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class click {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.letskodeit.com/practice");
		Thread.sleep(1000);
		Actions act=new Actions(driver);
		WebElement radiobutton = driver.findElement(By.id("benzradio"));
		//performing click action
//		Thread.sleep(1000);
//		act.click(radiobutton).perform();
		
		//alternate method
		act.moveToElement(radiobutton).click().build().perform();//if build meth is not declared, perform method will internally call build meth
		Thread.sleep(1000);
		driver.close();
	}

}
