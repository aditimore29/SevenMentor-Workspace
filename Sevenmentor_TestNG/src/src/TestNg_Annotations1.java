package src;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNg_Annotations1 {
	 @Test
	  public void ValidateUsername() 
	  {
	      Reporter.log("Exp and Act Username are matching, TC is Passed",true);
	  }
	  @Test
	  public void ValidateAmount() {
	      Reporter.log("Validating Amount , TC Passed",true);
	  }
	  @BeforeMethod
	  public void SignInToNeoStox() 
	  {
	      Reporter.log("SIgning To Neostox",true);
	  }
	  @BeforeClass
	  public void OpenNeoStox() 
	  {
	      Reporter.log("Opening Neostox App in  Browser ",true);
	  }
	  @AfterMethod
	  public void LogOutFromNeostox() {
	      Reporter.log("Logging out rom Neostox",true);
	  }
	  @AfterClass
	  public void CloseFromNeostox() {
	      Reporter.log("Closing The Browser",true);
	  }
}
