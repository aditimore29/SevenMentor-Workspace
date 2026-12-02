package NeoStoxPOMClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class SignInpage {
//	  @FindBy(xpath = "//input[@id=\\\"txt_mobilenumber\\\"]") private WebElement mobNo;
	@FindBy(xpath = "//input[@id='txt_mobilenumber']")
	private WebElement mobNo;

	  @FindBy(xpath= "//button[@id=\"frmsubmit\"]") private WebElement ContinueButton;
	  
	  public SignInpage(WebDriver driver) {
	        // TODO Auto-generated constructor stub
	        PageFactory.initElements(driver, this);
	    }
	  
//	  public void EnterMobileNumber(String value) {
//		  Reporter.log("Entering Mobile Number");
//	        mobNo.sendKeys(value);
//	    }
//	    
	    public void EnterConButton() throws InterruptedException {
	        ContinueButton.click();
	        Thread.sleep(2000);
	        
	    }

		public void EnterUsername(String value) {
			// TODO Auto-generated method stub
			Reporter.log("Entering Mobile Number");
	        mobNo.sendKeys(value);
		}
}
