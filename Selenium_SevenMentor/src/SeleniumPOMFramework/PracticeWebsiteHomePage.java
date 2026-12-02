package SeleniumPOMFramework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PracticeWebsiteHomePage {

	@FindBy(xpath = "//*[@id=\"examples\"]/div[1]/div[2]/div/div[1]/h3/a") WebElement TestLoginPageButton;
	
	public PracticeWebsiteHomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void GoToLoginPage() throws InterruptedException {
		TestLoginPageButton.click();
		Thread.sleep(1000);
	}

}
