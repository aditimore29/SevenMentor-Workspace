package DropDownSelection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultipleOptionSelectionDropdownPrac {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationcentral.com/demo/multi_select_dropdown.html");
		Thread.sleep(1000);
		
		WebElement dropdown = driver.findElement(By.id("dropdown-toggle"));
		Select fruits=new Select(dropdown);
		fruits.selectByContainsVisibleText("Date");
		Thread.sleep(1000);
		System.out.println("date is selected");
		
		fruits.selectByIndex(1);
		Thread.sleep(1000);
		System.out.println("Apple is selected");
		
		fruits.selectByValue("Cherry");
		Thread.sleep(1000);
		System.out.println("Cherry is selected");
		
		fruits.selectByValue("Grape");
		Thread.sleep(1000);
		System.out.println("Grape is selected");
		
		fruits.deselectByVisibleText("Date");
		Thread.sleep(1000);
		System.out.println("date is Deselected");
		
		fruits.deselectByIndex(1);
		Thread.sleep(1000);
		System.out.println("Apple is Deselected");
	}

}
