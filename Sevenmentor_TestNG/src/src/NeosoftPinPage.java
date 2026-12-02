package src;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class NeosoftPinPage {
    @FindBy(xpath = "//*[@id=\"pin-digit-1\"]") private WebElement Pin1;
    @FindBy(xpath = "//*[@id=\"pin-boxes\"]/div[2]/input") private WebElement Pin2;
    @FindBy(xpath = "//*[@id=\"pin-boxes\"]/div[3]/input") private WebElement Pin3;
    @FindBy(xpath = "//*[@id=\"pin-boxes\"]/div[4]/input") private WebElement Pin4;
    
    @FindBy(xpath = "//button[@id=\"frmsubmit\"]") private WebElement ContinueButton;
    
    public NeosoftPinPage(WebDriver driver) {
        // TODO Auto-generated constructor stub
        
        PageFactory.initElements(driver, this);
    }
    
    public void Enterpin() throws InterruptedException {
        // TODO Auto-generated method stub
        Pin1.sendKeys("1");
        Pin2.sendKeys("2");
        Pin3.sendKeys("3");
        Pin4.sendKeys("4");
        Thread.sleep(1000);

    }
    
    public void ClickContinueBtn() throws InterruptedException {
        // TODO Auto-generated method stub
        ContinueButton.click();
        
    }
}