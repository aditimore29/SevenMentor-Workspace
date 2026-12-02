package Popup_Handling;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hidden_Division_Popup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://neostox.com/");
		driver.findElement(By.xpath("//input[@id=\"txt_mobilenumber\"]")).sendKeys("9766367199");
		driver.findElement(By.xpath("//button[@id=\"frmsubmit\"]")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("1234");
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
		Thread.sleep(30000);
		System.out.println("First Popup");
		driver.findElement(By.xpath("//*[@id=\"modal_neostoxinfo\"]/div/div/div[3]/div/div/div/a")).click();
//		driver.findElement(By.xpath("//a[contains(text(),\"OK\")]")).click();
		System.out.println("Clicked on important popup");
		Thread.sleep(8000);
		
		System.out.println("Second Popup");
		driver.findElement(By.xpath("//*[@id=\"modal_shiftedtrialnew\"]/div/div/div/div[5]/a")).click();
		System.out.println("Click on Hello popup");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//*[@id=\"navbarDropdown\"]")).click();
		driver.findElement(By.xpath("//*[@id=\"lnk_logout\"]/span[2]")).click();
		System.out.println("Loogged Out!!!!");
		driver.close();
	}

}
