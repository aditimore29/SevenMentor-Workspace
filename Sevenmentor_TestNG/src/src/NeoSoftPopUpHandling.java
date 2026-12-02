package src;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;
import org.testng.annotations.Test;



public class NeoSoftPopUpHandling {
    @FindBy(xpath = "//*[@id=\"modal_neostoxinfo\"]/div/div/div[3]/div/div/div/a") private WebElement popup1;
    @FindBy(xpath = "//*[@id=\"modal_shiftedtrialnew\"]/div/div/div/div[5]/a") private WebElement popup2;
    @FindBy(xpath = "//*[@id=\"navbarSupportedContent\"]/ul/div/a") private WebElement dropdown;
    @FindBy(xpath = "//*[@id=\"lnk_logout\"]") private WebElement Logout;
    @FindBy(xpath = "/html/body/div[2]/main/section[1]/div/div/div[1]/h1") private WebElement TextValidation;
    
    public NeoSoftPopUpHandling(WebDriver driver) {
        // TODO Auto-generated constructor stub
        PageFactory.initElements(driver, this);
    }
    
    public void ClosePopup() throws InterruptedException {
        // TODO Auto-generated method stub
        Thread.sleep(25000);
        Reporter.log("Clicking on 1st popup",true);
        
        popup1.click();
        Thread.sleep(1000);
        Reporter.log("Clicking on 2nd popup",true);

        popup2.click();
    }
    
    public void clickondropdown() throws InterruptedException {
        // TODO Auto-generated method stub
        Thread.sleep(5000);
        dropdown.click();
    }
    
    public void ClickonLogout() throws InterruptedException {
        // TODO Auto-generated method stub
        Thread.sleep(5000);
        Logout.click();
        Thread.sleep(4000);

    }
    
    public void TextValidation() throws InterruptedException {
        // TODO Auto-generated method stub
        String Acttext="Before You Trade with Real Money";
        String ExptTxt = TextValidation.getText();
        Thread.sleep(4000);
       
        Reporter.log("Exp Text"+ExptTxt,true);
        if(ExptTxt.contains(Acttext)) {
            Reporter.log("Test case is Passed", true);
        } else {
        	 Reporter.log("Test case is Failed", true);
        }
    }
}