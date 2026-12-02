package Selenium_Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabledMethod{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://auth.discoveryplus.in/login?flow=OTPLogin");
		WebElement check=driver.findElement(By.xpath("//button[@type='submit']"));
				System.out.println(check.isEnabled());
		driver.findElement(By.xpath("//input[@id=\"mobileNumber\"]")).sendKeys("9646386389");
		Thread.sleep(1000);
		System.out.println(check.isEnabled());
		driver.close();
	}
}