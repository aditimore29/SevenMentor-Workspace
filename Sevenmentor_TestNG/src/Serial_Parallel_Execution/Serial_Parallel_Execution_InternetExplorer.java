package Serial_Parallel_Execution;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.Test;

public class Serial_Parallel_Execution_InternetExplorer {
	 @Test
	  public void f()
	  {
	      WebDriver driver = new InternetExplorerDriver();
	      driver.manage().window().maximize();
	      driver.get("https://byjus.com/");
	  }
}
