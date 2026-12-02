package OrangeHRM_Utility;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class OrangeHRM_Base {
  
	protected WebDriver driver;
	
	public static void launchBrowser(){
		driver.manage().window().maximize();
		Reporter.log("Launching Browser",true);
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		OrangeHRM_Utility.ImplicityWait(1000,driver);
		
	}

	public void CloseBrowser() {
		  if (driver != null) {
	          driver.quit();
	      }
	  }
}
