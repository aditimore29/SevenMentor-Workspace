package PracticeSet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PracticeOfWebPortal1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.htmlelements.com/demos/dropdownlist/multiple-selection/");
		Thread.sleep(2000);
		WebElement dropdown =driver.findElement(By.xpath("//span[@class='smart-action-button']")) ;
		dropdown.click();
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[text()='Affogato']")).click();
		driver.close();
	}

}
