package SeleniumPOMFramework;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PracticeWebsiteLoginPage {

	private WebDriver driver;
	
	@FindBy(xpath="//input[@id=\"username\"]") private WebElement Username;
	@FindBy(xpath="//input[@id=\"password\"]") private WebElement Password;
	@FindBy(xpath = "//*[@id=\"submit-login\"]") private WebElement LoginButton;
	
	public PracticeWebsiteLoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void EnterUserName() {
		System.out.println("Entering username");
		Username.sendKeys("practice");
	}
	
	public void EnterPassword() throws InterruptedException {
		System.out.println("Entering password");
		Password.sendKeys("SuperSecretPassword!");
		Thread.sleep(1000);

	}
	
	public void ClickOnLoginButton() throws InterruptedException {
	
		Actions act = new Actions(driver);
		act.scrollByAmount(50, 50).perform();
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.elementToBeClickable(LoginButton));
		 
		 
		 
		 LoginButton.click();
		System.out.println("CLicking on Login Button");
		LoginButton.click();
		System.out.println("Logged In successfully");
		Thread.sleep(1000);
		
	}
	
	
}
