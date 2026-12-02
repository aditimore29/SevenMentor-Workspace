import org.testng.annotations.Test;

public class NewTest {
  @Test
  public void f() 
  {
      WebDriver driver = new ChromeDriver();
        
        driver.manage().window().maximize();
        
        driver.get("https://neostox.com/");
        
        System.out.println("Hii < TC Passed");
        
        Reporter.log("Hii , TC is Passed",true);
  }
}
