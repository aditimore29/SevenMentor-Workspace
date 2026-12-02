package NeoStoxUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;


public class Base {
	protected WebDriver driver;
  
  public void launchBrowser() {
//	  	WebDriverManager.chromedriver().setup();
	  	driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://neostox.com/account/sign-in");
		utility.implicitWait(1000,driver);
		Reporter.log("Launching Browser",true);

  } 
  
  public void CloseBrowser() {
	  if (driver != null) {
          driver.quit();
      }
  }
}
