package src;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ImplicitWait {
  @Test
  public void f() {
	  WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      
      driver.get("https://byjus.com/");
      //Thread.sleep(10000);
      
      driver.manage().timeouts().implicitlyWait(Duration.ofHours(1));
      
      System.out.println(driver.getTitle());
  }
}
