package Popup_Handling;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_Popup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.letskodeit.com/practice");
			driver.findElement(By.id("alertbtn")).click();
			Alert alert= driver.switchTo().alert();   //Switch focus to alert popup
			alert.accept();
			Thread.sleep(1000);
			System.out.println("Clicked on ok button");
			Thread.sleep(1000);

			driver.findElement(By.id("confirmbtn")).click();
			Alert alt=driver.switchTo().alert();
			alt.dismiss();
			Thread.sleep(1000);
			System.out.println("Clicked on cancle button");	
			
			
		//alert popup with text boxes	
			driver.get("https://demoqa.com/alerts");
			driver.findElement(By.id("promtButton")).click();
			Alert alert1 = driver.switchTo().alert();
			alert.sendKeys("patil");
			Thread.sleep(2000);
			alert.accept();
			System.out.println("CLicked on acccept");
			
			Thread.sleep(1000);

			driver.findElement(By.id("timerAlertButton")).click();
			Alert al=driver.switchTo().alert();
			Thread.sleep(1000);

			al.accept();
			System.out.println("Handled 5 sec alert");
			driver.close();

	}

}
