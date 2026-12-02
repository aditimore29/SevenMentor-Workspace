package NeoStoxTestClasses;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import NeoStoxPOMClasses.DashBoardPage;
import NeoStoxPOMClasses.HomePage;
import NeoStoxPOMClasses.PinPage;
import NeoStoxPOMClasses.SignInpage;
import NeoStoxUtility.Base;
import NeoStoxUtility.utility;

public class NeoStoxValidateUserNameFromPropertyFile extends Base{
	HomePage home;
	SignInpage signIn;
	PinPage pass;
	DashBoardPage dash;
	String s="TC 12";
	String pin;
	Properties prop;
	FileInputStream file;
	String username, Password, UsernameOfNeostox, Account_Balance;
	
	@BeforeClass
	public void launchNeoStoxApp() throws EncryptedDocumentException, IOException, InterruptedException
	{
		launchBrowser();                             //method from neoStoxBase.Base
		home= new HomePage(driver);
		signIn= new SignInpage(driver);
		pass= new PinPage(driver);
		dash= new DashBoardPage(driver);
		prop=new Properties();
		file=new FileInputStream("C:\\Users\\HP\\eclipse-workspace\\Sevenmentor_TestNG\\src\\NeoStoxUtility\\NeoStoxPropertyFile.properties");
		prop.load(file);
		
		Reporter.log("Clicked on Mobile no text filed");
	//signIn.EnterUsername(utility.readDataFromExcel(0, 0)); //fetching user mobile number from excel sheet
		
	signIn.EnterUsername(utility.readDataFromPropertyFile("username"));
	
	utility.implicitWait(1000, driver);
	signIn.EnterConButton();
	Reporter.log("Clicking on Submit button", true);
	utility.implicitWait(1000, driver);

	pin = "";
//	for (int i = 1; i <= 4; i++) {
////		pin += utility.readDataFromExcel(i, 0);  // append each digit
//		pin += utility.readDataFromPropertyFile("Pass"+i);
//
//	}
	pin += utility.readDataFromPropertyFile("Password");
		pass.EnterPassword(pin);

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
//	Assert.assertEquals(dash.getActualUsername(), utility.readDataFromExcel(0, 1),"Actual and Expected UserNames are not matching TC is failed");
	Assert.assertEquals(dash.getActualUsername(), utility.readDataFromPropertyFile("UsernameOfNeostox"), "Actual and Expected UserNames are not matching TC is failed");
	Reporter.log("Actual and Expected UserNames are Matching, TC passed", true);
	utility.takeScreenshot(driver, s);
	}
	@Test(priority=2)
	public void validateUserAccountBalance() throws EncryptedDocumentException, IOException
	{
//	Assert.assertEquals(dash.getActualBalance(),utility.readDataFromExcel(0, 2),"Actual and Expected Account Balance are not matching TC is failed\"" );
	Assert.assertEquals(dash.getActualBalance(),utility.readDataFromPropertyFile("Account_Balance"));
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
