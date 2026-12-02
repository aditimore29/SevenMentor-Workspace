package Testng_Keywords;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class TimeOut {
  @Test
  public void f() {
	  Reporter.log("Test case F is running");
  }
  
  @Test
  public void g() {
	  Reporter.log("Test case g is running");
  }
  
  @Test(timeOut = 100)
  public void a() throws InterruptedException {
	  Thread.sleep(1000);
	  Reporter.log("Test case a is running");
  }
  
  @Test
  public void b() {
	  Reporter.log("Test case b is running");
  }
}
