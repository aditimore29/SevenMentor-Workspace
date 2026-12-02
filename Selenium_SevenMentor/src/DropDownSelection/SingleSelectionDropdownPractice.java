package DropDownSelection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectionDropdownPractice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/dropdown");
		Thread.sleep(1000);
		 
		WebElement dropdown = driver.findElement(By.id("dropdown"));
		Select select=new Select(dropdown);
		select.selectByVisibleText("Option 2");
		System.out.println("selected option 2");
		Thread.sleep(1000);
		
		select.selectByIndex(1);
		System.out.println("selected option 1");
		Thread.sleep(1000);
		
		select.selectByValue("2");
		System.out.println("selected option 2");
		Thread.sleep(1000);
		
		
		WebElement DOB = driver.findElement(By.id("elementsPerPageSelect"));
		Select s1=new Select(DOB);
		s1.selectByVisibleText("10");
		System.out.println("selected 10");
		Thread.sleep(1000);
		
		s1.selectByIndex(1);
		System.out.println("Selected 20");
		Thread.sleep(1000);
		
		s1.selectByValue("100");
		Thread.sleep(1000);
		System.out.println("selected 100");
		
		WebElement country = driver.findElement(By.id("country"));
		Select co=new Select(country);
		co.selectByContainsVisibleText("India");
		Thread.sleep(1000);
		System.out.println("india is selected");

		co.selectByIndex(2);
		Thread.sleep(1000);
		System.out.println("albania is selected");
		
		co.selectByValue("AW");
		Thread.sleep(1000);
		System.out.println("aruba is selected");
		
		
		driver.close();

	}

}
