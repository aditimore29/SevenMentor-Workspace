package DropDownSelection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleDropDownSelection {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.letskodeit.com/practice");
		//xpath of dropdown
		WebElement dropdown = driver.findElement(By.xpath("//select[@id='carselect']"));
//		method 1- by passing dropdown object
//		Select list=new Select(dropdown);
//		list.selectByContainsVisibleText("Benz");
		
//		Method 2- directly click using click method 
		driver.findElement(By.xpath("//option[@value='honda']")).click();
		Thread.sleep(1000);
		driver.close();
	}

}
