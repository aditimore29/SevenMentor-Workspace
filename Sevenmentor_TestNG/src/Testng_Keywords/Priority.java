package Testng_Keywords;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Priority {
    @Test(priority = 12)
      public void f() 
      {
          Reporter.log("TC F is Running",true);
      }
      @Test(priority = -23)
      public void E() 
      {
          Reporter.log("TC E is Running",true);
      }
      @Test
      public void B() 
      {
          Reporter.log("TC B is Running",true);
      }
      @Test(priority = -12)
      public void C() 
      {
          Reporter.log("TC C is Running",true);
      }
      @Test(priority = 34)
      public void A() 
      {
          Reporter.log("TC A is Running",true);
      }
      @Test
      public void D() 
      {
          Reporter.log("TC D is Running",true);
      }
}