package Testng_Keywords;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Enabled {
    @Test
      public void f() 
      {
          Reporter.log("TC F is Running",true);
      }
      @Test
      public void E() 
      {
          Reporter.log("TC E is Running",true);
      }
      @Test
      public void B() 
      {
          Reporter.log("TC B is Running",true);
      }
      @Test(enabled = false)
      public void C() 
      {
          Reporter.log("TC C is Running",true);
      }
      @Test(enabled = false)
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
