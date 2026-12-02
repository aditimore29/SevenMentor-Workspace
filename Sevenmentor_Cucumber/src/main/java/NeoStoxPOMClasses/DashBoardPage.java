package NeoStoxPOMClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Reporter;

public class DashBoardPage {
@FindBy(xpath = "//*[@id=\"lbl_username\"]") private WebElement Username;
@FindBy(xpath="//span[@id='lbl_curbalancetop']")	private WebElement AccBalance;
@FindBy (xpath ="//a[@id='navbarDropdown']") private WebElement OptionList;
@FindBy(xpath = "//*[@id=\"lnk_logout\"]/span[2]") private WebElement LogOutButton;
@FindBy(xpath ="//*[@id=\"modal_shiftedtrialnew\"]/div/div/div/div[5]/a")private WebElement PopUp1;
@FindBy(xpath="(//a[@class=\"btn btn-sm neobutton\"])[7]")private WebElement PopUp2;

	public DashBoardPage(WebDriver driver) 
	{
	    PageFactory.initElements(driver, this);
	}
	public String getActualUsername() 
	{	   
	    String actualUsername= Username.getText();
	    Reporter.log("Actual username is "+actualUsername);
	    return actualUsername;
	} 
	public String getActualBalance()
	{
	String actualBalance=AccBalance.getText();
	Reporter.log("Actual Balance is " +actualBalance);
	return actualBalance;
	}
	public void PopUpHandling() throws InterruptedException
	{
		PopUp1.click();
		Thread.sleep(20000);
		PopUp2.click();
		Thread.sleep(20000);
	}
	public void ClickOnOptionList() throws InterruptedException
	{            OptionList.click();
		Thread.sleep(2000);   
	}
	public void ClickOnLogOutButton() 
	{
	     LogOutButton.click();
	}
}
