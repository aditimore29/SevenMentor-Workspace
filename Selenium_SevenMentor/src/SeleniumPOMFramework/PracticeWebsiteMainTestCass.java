package SeleniumPOMFramework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeWebsiteMainTestCass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://practice.expandtesting.com/");
		
		PracticeWebsiteHomePage HomePage=new PracticeWebsiteHomePage(driver);
		HomePage.GoToLoginPage();
		
		PracticeWebsiteLoginPage LoginPage=new PracticeWebsiteLoginPage(driver);
		LoginPage.EnterUserName();
		LoginPage.EnterPassword();
		LoginPage.ClickOnLoginButton();
		
		PracticeWebsiteLogoutPage LogoutPage=new PracticeWebsiteLogoutPage(driver);
		LogoutPage.textValidation();
		LogoutPage.ClickOnLogoutButton();
		
		
		driver.close();
	}

}
