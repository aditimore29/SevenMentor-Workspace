package NeoStoxStepDefination;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import NeoStoxPOMClasses.DashBoardPage;
import NeoStoxPOMClasses.PinPage;
import NeoStoxPOMClasses.SignInpage;
import NeoStoxUtility.Base;
import NeoStoxUtility.utility;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Neostox_Step_Definatin extends Base{
	   WebDriver driver;
	    SignInpage signIn;
	        
	        PinPage pinpage;
	        DashBoardPage dash;
	        
	        
	        @Given("^User Opens the browser$")
	        public void openbrowser() 
	        {
	        	launchBrowser();
	        }
	                                                        //Reguler expression
	        @And("User launch portal of neostox with url {string}")// regular Expression
	        public void LaunchPortal(String url) 
	        {
	            
	            driver = new ChromeDriver();
	            driver.get(url);
	            utility.implicitWait(1000, driver);
	        }
	        
//	        @When("^User click on signIn button on Homepage$")
//	        public void clickOnSignInButtonOnHomePage() throws InterruptedException 
//	        {
//	            signIn = new SignInpage(driver);
//	            signIn.EnterConButton();
//	            
//	        }
	        @When("User add the phone number as {string} & click on signin button")
	        public void addPhoneNumber(String MobNum) throws InterruptedException 
	        {
	            signIn = new SignInpage(driver);
	            
	            signIn.EnterUsername(MobNum);
	            signIn.EnterConButton();
	            utility.implicitWait(1000, driver);

	        }
	        @And("^User add the password as \\\"(.*)\\\" & click on signin button$")
	        public void addPassword(String password) 
	        {
	            pinpage = new PinPage(driver);
	            pinpage.EnterPassword(password);
	            pinpage.ClickOnpasswordSubmitButton();
	            utility.implicitWait(1000, driver);
	            
	        }
	        
	        @Then("^Handle the Popups$")
	        public void PopUpHandle() throws InterruptedException {
	            utility.implicitWait(1000, driver);

	        	 dash=new DashBoardPage(driver);

	        	 dash.PopUpHandling();
	        }
	        
	        @And("^capture the pageTitle of dashboard page$")
	        public void pagetitleOfDashBoardPage() 
	        {
	            System.out.println(driver.getTitle());
	        }
	        
	        @And("^click on the logout button$")
	        public void clickOnLogOutButton() throws InterruptedException 
	        {
	            dash=new DashBoardPage(driver);
	            dash.ClickOnOptionList();
	            dash.ClickOnLogOutButton();
	        }
}
