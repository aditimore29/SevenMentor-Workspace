package ListenersPackage;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ListenersPackage.ListnerClass.class)   //@Listeners(PackageName.ListnerClassName.class)
public class TestCaseTest {
  @Test
  public void f() {
	  Reporter.log("Test case F is Running !!!!",true);
  }
  
  @Test
  public void A() {
	  Reporter.log("Test case A is Running !!!!",true);
  }
  
  @Test
  public void P() {
	  Assert.fail();	//To fail the test case
	  Reporter.log("Test case P is Running !!!!",true);
  }
  
  @Test(dependsOnMethods = "P")			//if test case p is passed the this test case will run
  public void D() {
	  
	  Reporter.log("Test case D is Running !!!!",true);
  }
  
  @Test
  public void B() {
	  Reporter.log("Test case B is Running !!!!",true);
  }
  
}
