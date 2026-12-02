package Serial_Parallel_Execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Serial_Parallel_Execution_Chrome {
	 @Test
	  public void f()
	{
		 WebDriver driver = new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://byjus.com/");
	  }
}
