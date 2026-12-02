package iframes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframe1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice-automation.com/iframes/");
		Thread.sleep(2000);
//		WebElement child_iframe = driver.findElement(By.id("iframe-2"));
		Thread.sleep(2000);

		driver.switchTo().frame("iframe-2");
		System.out.println("Switched to iframe");
		Thread.sleep(1000);
		driver.close();
	}

}
