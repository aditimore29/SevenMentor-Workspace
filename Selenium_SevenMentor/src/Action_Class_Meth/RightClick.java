package Action_Class_Meth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		Actions act=new Actions(driver);
		WebElement rightClick = driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		Thread.sleep(1000);
//		act.contextClick(rightClick).perform();
		
//		alternate method
		act.moveToElement(rightClick).contextClick().perform();
		driver.close();
	}

}
