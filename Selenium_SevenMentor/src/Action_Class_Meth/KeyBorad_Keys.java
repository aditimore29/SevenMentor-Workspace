package Action_Class_Meth;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBorad_Keys {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	        
	        Actions act = new Actions(driver);
	        
	        WebElement dd = driver.findElement(By.xpath("//*[@id=\"dropdown-class-example\"]"));
	       Thread.sleep(1000);
	        act.click(dd).perform();
//	        act.sendKeys(Keys.ARROW_DOWN).perform();
//	        Thread.sleep(1000);
//	        act.sendKeys(Keys.ARROW_DOWN).perform();
//	          Thread.sleep(1000);
//	        act.sendKeys(Keys.ARROW_DOWN).perform();
//	          Thread.sleep(1000);
//	        act.sendKeys(Keys.ENTER).perform();
	        for(int i=1;i<=3;i++) {
	            act.sendKeys(Keys.ARROW_DOWN).perform();
	        }
	        act.sendKeys(Keys.ENTER).perform();
	        Thread.sleep(1000);
	        WebElement text = driver.findElement(By.id("name"));
	        
	        act.keyDown(text,Keys.SHIFT).sendKeys("p").keyUp(Keys.SHIFT).sendKeys("une").perform();
	    
	        
	        WebElement txt2 = driver.findElement(By.id("displayed-text"));
	        Thread.sleep(1000);
	        act.keyDown(txt2,Keys.SHIFT).sendKeys("s").keyUp(Keys.SHIFT).sendKeys("oftware").sendKeys(Keys.SPACE).keyDown(Keys.SHIFT).sendKeys("t").keyUp(Keys.SHIFT).sendKeys("esting").perform();
	        driver.close();
	}

}
