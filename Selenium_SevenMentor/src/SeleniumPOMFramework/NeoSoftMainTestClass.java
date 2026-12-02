package SeleniumPOMFramework;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NeoSoftMainTestClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://neostox.com/account/sign-in");
		
		NeoSoftLoginPage login=new NeoSoftLoginPage(driver);
		login.EnterMobileNumber();
		login.EnterConButton();
		
		NeooftPinPage pin=new NeooftPinPage(driver);
		pin.Enterpin();
		pin.ClickContinueBtn();
		
		NeoSoftPopUpHandling popup=new NeoSoftPopUpHandling(driver);
		popup.ClosePopup();
		popup.clickondropdown();
		popup.ClickonLogout();
		popup.TextValidation();
		
		driver.close();
		
	}
	

}
