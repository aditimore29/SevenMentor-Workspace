package PracticeSet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeOfWebPortal {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		driver.findElement(By.xpath("//input[@name=\"firstName\"]")).sendKeys("New");
		
		driver.findElement(By.xpath("//input[@name=\"lastName\"]")).sendKeys("user");
		driver.findElement(By.xpath("//input[@name='phone']")).sendKeys("9834653826");
		driver.findElement(By.xpath("//input[@name='userName']")).sendKeys("abc@gmail.com");
		driver.findElement(By.xpath("//input[@name='address1']")).sendKeys("abc 1/73");
		driver.findElement(By.xpath("//input[@name='city']")).sendKeys("goa");
		driver.findElement(By.xpath("//input[@name='state']")).sendKeys("goa");
		driver.findElement(By.xpath("//input[@name='postalCode']")).sendKeys("400343");
		driver.findElement(By.xpath("//option[@value='BRUNEI']")).click();
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("New User");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("12345678");
		driver.findElement(By.xpath("//input[@name='confirmPassword']")).sendKeys("12345678");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class=\"cb-close\"]")).click();

		driver.findElement(By.xpath("//input[@name='submit']")).click();
		
		Thread.sleep(1000);
		Object LoggedIn = driver.findElement(By.xpath("//font[contains(text(),\"Thank you for registering\")]"));
		if((boolean) LoggedIn) {
			System.out.println("Registered Successfully !!!!!!!");
		} else {
			System.out.println("Try Again !!!!");
		}
		driver.close();
		
		
	}

}
