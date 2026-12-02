package DropDownSelection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultipleSelectionInDropdown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.letskodeit.com/practice");
		//xpath of dropdown
		WebElement dropdown = driver.findElement(By.xpath("//select[@name='multiple-select-example']"));
//		method 1- by passing dropdown object
		Select list=new Select(dropdown);
		list.selectByContainsVisibleText("Apple");
		Thread.sleep(1000);	
		list.selectByIndex(1);
		Thread.sleep(1000);
		list.selectByValue("peach");
		Thread.sleep(1000);

//		Method 2- directly click using click method 
//		driver.findElement(By.xpath("//option[@value='orange']")).click();
		
		
//		deselect all
		list.deselectByIndex(1);
		list.deSelectByContainsVisibleText("Apple");
		list.deselectByValue("peach");
		driver.close();
	}
}
