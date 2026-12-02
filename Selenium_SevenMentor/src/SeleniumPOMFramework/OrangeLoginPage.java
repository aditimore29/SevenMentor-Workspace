package SeleniumPOMFramework;

import java.net.http.WebSocket;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrangeLoginPage {
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input") private WebElement Username;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input") private WebElement Password;
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button") private WebElement LoginButton;
	
	public OrangeLoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void EnterUsername(String username) {
		Username.sendKeys(username);
		
	}
	
	public void EnterPassword(String password) {
		Password.sendKeys(password);
	}
	
	public void ClickOnLoginButton() throws InterruptedException {
		LoginButton.click();
		Thread.sleep(3000);
	}
}
