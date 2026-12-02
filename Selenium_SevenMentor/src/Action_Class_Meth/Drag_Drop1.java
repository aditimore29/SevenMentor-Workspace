package Action_Class_Meth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Drag_Drop1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.tutorialspoint.com/selenium/practice/droppable.php");
		driver.findElement(By.xpath("//button[@id=\"nav-profile-tab\"][1]")).click();
		Actions act=new Actions(driver);
		WebElement drag = driver.findElement(By.xpath("//div[@id=\"div2\"]"));
		WebElement drop = driver.findElement(By.xpath("//div[@id=\"div1\"]"));
		Thread.sleep(1000);
//		act.dragAndDrop(drag, drop).perform();
		
//		alternate method
		act.clickAndHold(drag).moveToElement(drop).release().perform();
		driver.close();
	}

}
