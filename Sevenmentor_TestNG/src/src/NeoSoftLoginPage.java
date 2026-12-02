package src;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class NeoSoftLoginPage {
    @FindBy(xpath = "//input[@id=\"txt_mobilenumber\"]") private WebElement mobNo;
    @FindBy(xpath= "//button[@id=\"frmsubmit\"]") private WebElement ContinueButton;
    
    
    public NeoSoftLoginPage(WebDriver driver) {
        // TODO Auto-generated constructor stub
        PageFactory.initElements(driver, this);
    }
    
    public void EnterMobileNumber() {
        mobNo.sendKeys("9834624107");
    }
    
    public void EnterConButton() throws InterruptedException {
        ContinueButton.click();
        Thread.sleep(2000);
    }
    
}