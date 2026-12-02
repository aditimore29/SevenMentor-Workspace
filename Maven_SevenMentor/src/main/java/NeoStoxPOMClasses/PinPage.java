package NeoStoxPOMClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class PinPage {
//	@FindBy(xpath = "//*[@id=\"accessPinModel_accsspin\"]") private WebElement PasswordField;
	@FindBy(xpath = "//*[@id=\"pin-digit-1\"]") private WebElement Pin1;
    @FindBy(xpath = "//*[@id=\"pin-boxes\"]/div[2]/input") private WebElement Pin2;
    @FindBy(xpath = "//*[@id=\"pin-boxes\"]/div[3]/input") private WebElement Pin3;
    @FindBy(xpath = "//*[@id=\"pin-boxes\"]/div[4]/input") private WebElement Pin4;
	@FindBy(xpath = "//*[@id=\"frmsubmit\"]") private WebElement submitPassword;
	public PinPage(WebDriver driver) 
	
	{
	    PageFactory.initElements(driver, this);
	}
	public void EnterPassword(String value) 
	{
		 if (value.length() != 4) {
		        throw new IllegalArgumentException("PIN must be 4 digits");
		    }
		    Reporter.log("Entering PIN digits", true);
		    Pin1.sendKeys(String.valueOf(value.charAt(0)));
		    Pin2.sendKeys(String.valueOf(value.charAt(1)));
		    Pin3.sendKeys(String.valueOf(value.charAt(2)));
		    Pin4.sendKeys(String.valueOf(value.charAt(3)));
    }
	 public void ClickOnpasswordSubmitButton()
	 {
	    submitPassword.click();
	}

}
