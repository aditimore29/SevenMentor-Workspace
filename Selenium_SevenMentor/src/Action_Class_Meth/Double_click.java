package Action_Class_Meth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Double_click {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		Actions act=new Actions(driver);
		WebElement dobleClick = driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		Thread.sleep(1000);
//		act.doubleClick(dobleClick).perform();
		
		  act.moveToElement(dobleClick).doubleClick().perform();//alternate
		driver.close();
		
	}

}
