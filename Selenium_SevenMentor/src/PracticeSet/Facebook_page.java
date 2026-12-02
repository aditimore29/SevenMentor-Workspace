package PracticeSet;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Facebook_page {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php");
		Thread.sleep(1000);
		Actions act=new Actions(driver);
		WebElement fname = driver.findElement(By.xpath("//*[@id=\"_R_1cl2p4jikacppb6amH1_\"]"));
		act.keyDown(fname,Keys.SHIFT).sendKeys("n").keyUp(Keys.SHIFT).sendKeys("eha").perform();//Sending text Neha to the element
		Thread.sleep(1000);
		
		WebElement sname = driver.findElement(By.xpath("//*[@id=\"_R_1kl2p4jikacppb6amH1_\"]"));
		act.keyDown(sname, Keys.SHIFT).sendKeys("p").keyUp(Keys.SHIFT).sendKeys("atil").perform(); ///Sending text Patil to the element
		Thread.sleep(1000);
		
		WebElement dob_dropdown_day = driver.findElement(By.xpath("//*[@id=\"_r_3_\"]/div"));
		act.click(dob_dropdown_day).perform();	//clicked on dropdown arrow
		for(int i=0;i<7;i++) {
			act.sendKeys(Keys.ARROW_DOWN).perform();// 7 times clicking on down arrow
			Thread.sleep(1000);
		}
		act.sendKeys(Keys.ENTER).perform(); //clicking on enter key
		WebElement dob_dropdown_month = driver.findElement(By.xpath("//*[@id=\"_r_9_\"]/div"));
		act.click(dob_dropdown_month).perform();  //clicked on dropdown arrow
		for(int i=0;i<=3;i++) {
			act.sendKeys(Keys.ARROW_DOWN).perform();// 3 times clicking on down arrow
			Thread.sleep(1000);
		}
		act.sendKeys(Keys.ENTER).perform(); //clicking on enter key
		
		WebElement dob_dropdown_year = driver.findElement(By.xpath("//*[@id=\"_r_f_\"]/div"));
		act.click(dob_dropdown_year).perform(); //clicked on dropdown arrow
		for(int i=0;i<=5;i++) {
			act.sendKeys(Keys.ARROW_DOWN).perform();//5 times clicking on down arrow
			Thread.sleep(1000);
		}
		act.sendKeys(Keys.ENTER).perform();//clicking on enter key
		
		WebElement dropdown_gender = driver.findElement(By.xpath("//*[@id=\"_R_mad6p4jikacppb6amH2_\"]/div"));
		act.click(dropdown_gender).perform();
		act.sendKeys(Keys.ARROW_DOWN).perform();
		Thread.sleep(1000);
		act.sendKeys(Keys.ENTER).perform();
		
		WebElement mob_num = driver.findElement(By.xpath("//*[@id=\"_R_6ad8p4jikacppb6amH1_\"]"));
		act.click(mob_num).perform();
		act.sendKeys(Keys.NUMPAD9).perform();
		act.sendKeys(Keys.NUMPAD8).perform();
		act.sendKeys(Keys.NUMPAD4).perform();
		act.sendKeys(Keys.NUMPAD6).perform();
		act.sendKeys(Keys.NUMPAD3).perform();
		act.sendKeys(Keys.NUMPAD7).perform();
		act.sendKeys(Keys.NUMPAD3).perform();
		act.sendKeys(Keys.NUMPAD7).perform();
		act.sendKeys(Keys.NUMPAD0).perform();
		act.sendKeys(Keys.NUMPAD7).perform();
		
		Thread.sleep(1000);
		
		WebElement pass = driver.findElement(By.xpath("//*[@id=\"_R_clap4jikacppb6amH1_\"]"));
		act.keyDown(pass,Keys.SHIFT).sendKeys("p").keyUp(Keys.SHIFT).sendKeys("atil").keyDown(Keys.SHIFT).sendKeys("2").keyUp(Keys.SHIFT).sendKeys(Keys.NUMPAD1).sendKeys(Keys.NUMPAD2).perform();
		Thread.sleep(1000);
		
		WebElement submit_button = driver.findElement(By.xpath("//div[@class=\"x1ja2u2z x78zum5 x2lah0s x1n2onr6 xl56j7k x6s0dn4 xozqiw3 x1q0g3np x972fbf x10w94by x1qhh985 x14e42zd x9f619 xtvsq51 xqbgfmv xbe3n85 x7a1id4 x1d9i5bo x1xila8y x1bumbmr xc8cyl1\"]"));
//		act.click(submit_button).perform();
		act.moveToElement(submit_button).click().build().perform();
		Thread.sleep(1000);
		System.out.println("Form submitted");
		driver.close();
	}

}
