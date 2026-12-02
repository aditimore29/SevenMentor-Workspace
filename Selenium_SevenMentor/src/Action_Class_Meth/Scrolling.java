package Action_Class_Meth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Scrolling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://en.wikipedia.org/wiki/India");
        
        WebElement eth = driver.findElement(By.xpath("//*[@id=\"Etymology\"]"));

        Actions act = new Actions(driver);
        Thread.sleep(1000);
        act.scrollToElement(eth).perform();
        Thread.sleep(1000);
        act.scrollByAmount(0, 900).perform();
        Thread.sleep(1000);
        act.scrollByAmount(0, 900).perform();
        Thread.sleep(1000);
        act.scrollByAmount(0, -9000).perform(); 
        driver.close();
	}

}
