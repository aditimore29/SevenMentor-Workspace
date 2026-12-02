package NeoStoxTestClasses;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import NeoStoxPOMClasses.DashBoardPage;
import NeoStoxPOMClasses.HomePage;
import NeoStoxPOMClasses.PinPage;
import NeoStoxPOMClasses.SignInpage;
import NeoStoxUtility.Base;
import NeoStoxUtility.utility;

public class NeoStoxValidateUserName extends Base{
	HomePage home;
	SignInpage signIn;
	PinPage pass;
	DashBoardPage dash;
	String s="TC 12";
	String pin;
	
	@BeforeClass
	public void launchNeoStoxApp() throws EncryptedDocumentException, IOException, InterruptedException
	{
		launchBrowser();                             //method from neoStoxBase.Base
		home= new HomePage(driver);
		signIn= new SignInpage(driver);
		pass= new PinPage(driver);
		dash= new DashBoardPage(driver);

		
		Reporter.log("Clicked on Mobile no text filed");
	signIn.EnterUsername(utility.readDataFromExcel(0, 0)); //fetching user mobile number from excel sheet
	utility.implicitWait(1000, driver);
	signIn.EnterConButton();
	Reporter.log("Clicking on Submit button", true);
	utility.implicitWait(1000, driver);

	pin = "";
	for (int i = 1; i <= 4; i++) {
	    pin += utility.readDataFromExcel(i, 0);  // append each digit
	}
	pass.EnterPassword(pin);    
	utility.implicitWait(1000, driver);
	pass.ClickOnpasswordSubmitButton();
	Reporter.log("Clicking on Password Submit button", true);
	utility.implicitWait(1000, driver);  

	}
	
	@Test(priority=1)
	public void validateUserName() throws EncryptedDocumentException, IOException, InterruptedException
	{
		utility.implicitWait(5000, driver);
	dash.PopUpHandling();
	Assert.assertEquals(dash.getActualUsername(), utility.readDataFromExcel(0, 1),"Actual and Expected UserNames are not matching TC is failed");
	Reporter.log("Actual and Expected UserNames are Matching, TC passed", true);
	utility.takeScreenshot(driver, s);
	}
	@Test(priority=2)
	public void validateUserAccountBalance() throws EncryptedDocumentException, IOException
	{
	Assert.assertEquals(dash.getActualBalance(),utility.readDataFromExcel(0, 2),"Actual and Expected Account Balance are not matching TC is failed\"" );
	Reporter.log("Actual and Expected Account Balance are Matching, TC passed", true);
	}
	
	

	@AfterClass
	public void Logout() throws InterruptedException
	{
		utility.implicitWait(1000, driver);
		 dash.ClickOnOptionList();
		 utility.implicitWait(1000, driver); 
		 dash.ClickOnLogOutButton();
		 driver.close();
	}



}
