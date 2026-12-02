package src;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NeoSoftMainTestClass {

    WebDriver driver;

    @BeforeClass
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://neostox.com/account/sign-in");
    }

    @Test
    public void neosoftTest() throws InterruptedException {

        NeoSoftLoginPage login = new NeoSoftLoginPage(driver);
        login.EnterMobileNumber();
        login.EnterConButton();

        NeosoftPinPage pin = new NeosoftPinPage(driver);
        pin.Enterpin();
        pin.ClickContinueBtn();

        NeoSoftPopUpHandling popup = new NeoSoftPopUpHandling(driver);
        popup.ClosePopup();
        popup.clickondropdown();
        popup.ClickonLogout();
        popup.TextValidation();
    }

    @AfterClass
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}