package Selenium_Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.letskodeit.com/practice");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='autosuggest']")).sendKeys("Testing");
		Thread.sleep(1000);
        driver.findElement(By.xpath("//input[@id='autosuggest']")).clear();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id=\"bmwcheck\"]")).click();
		WebElement Title = driver.findElement(By.xpath("//h1[text()=\"Practice Page\"]"));
		System.out.println(Title.getText());
		System.out.println("Current URL " +driver.getCurrentUrl());
		
//		To navigate another url 
		driver.navigate().to("https://www.letskodeit.com/courses");
//		To navigate back
		driver.navigate().back();
		Thread.sleep(1000);
		driver.navigate().forward();
		System.out.println(driver.getTitle());
		Thread.sleep(1000);
		System.out.println(driver.getCurrentUrl());
		driver.navigate().refresh();
		
		driver.close();
		
		
		
	}

}
