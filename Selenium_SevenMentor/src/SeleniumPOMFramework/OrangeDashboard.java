package SeleniumPOMFramework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrangeDashboard {
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/p") private WebElement DropdownArrow;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/ul/li[4]/a") private WebElement LogOutButton;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/h5") private WebElement textValidation;
	
	
	public OrangeDashboard(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void ClickonDropdown() {
		
		
		DropdownArrow.click();
		}
	
	public void ClickOnLogOutButton() throws InterruptedException {
		Thread.sleep(3000);
		LogOutButton.click();
		Thread.sleep(3000);
		String expectedText = "Login";
		String actualText = textValidation.getText();
		if(expectedText.equals(actualText)) {
		System.out.println("Test Case is passed");
		
	} else {
		System.out.println("Test Case is Failed");
	}
		
		
}
}
