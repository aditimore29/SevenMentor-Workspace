package SeleniumPOMFramework;

import java.security.PrivateKey;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PracticeWebsiteLogoutPage {
		@FindBy(xpath = "//h4[text()=\"Welcome to the Secure Area. When you are done click logout below.\"]") private WebElement ActualText;
		@FindBy(xpath = "//i[text()=\" Logout\"]") private WebElement LogOutButton;
		String ExpText, ActText;
		
	public PracticeWebsiteLogoutPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}	
		public void textValidation() {
			ExpText="Welcome to the Secure Area";
			ActText=ActualText.getText();
			
			if(ActText.contains(ExpText)) {
				System.out.println("Test Case Passed");
			} else {
				System.out.println("Test Case is Failed");
			}
		}
		
		public void ClickOnLogoutButton() {
			LogOutButton.click();
			System.out.println("Clicked on logout button");
		}
}
