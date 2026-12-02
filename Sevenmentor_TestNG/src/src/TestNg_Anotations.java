package src;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNg_Anotations {
	 @Test
	  public void D() 
	  {
	      Reporter.log("TC D is Executing",true);
	  }
	  @BeforeClass
	  public void B() 
	  {
	      Reporter.log("TC B is Running",true);
	  }
	  @AfterMethod
	  public void E() 
	  {
	      Reporter.log("TC E is Running",true);
	  }
	  @BeforeMethod
	  public void C() 
	  {
	      Reporter.log("TC c is Running",true);
	  }
	  @AfterClass
	  public void F() 
	  {
	      Reporter.log("TC F is Running",true);
	  }
	  @BeforeTest
	  public void A() 
	  {
	      Reporter.log("TC A is Running",true);
	  }
	  @AfterTest
	  public void G() 
	  {
	      Reporter.log("TC G is Running",true);
	  }
}
