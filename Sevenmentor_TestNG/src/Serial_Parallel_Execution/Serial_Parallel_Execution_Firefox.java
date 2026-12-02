package Serial_Parallel_Execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class Serial_Parallel_Execution_Firefox {
	 @Test
	  public void f()
	{
	     WebDriver driver=new FirefoxDriver();
	      driver.manage().window().maximize();
	      driver.get("https://byjus.com/");
	  }
}
