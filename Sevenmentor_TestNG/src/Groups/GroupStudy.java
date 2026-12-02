package Groups;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class GroupStudy {
    @Test(groups = "Reg")
      public void f() 
      {
          Reporter.log("TC F is Running",true);
      }
      @Test(groups = "San")
      public void E() 
      {
          Reporter.log("TC E is Running",true);
      }
      @Test()
      public void B() 
      {
          Reporter.log("TC B is Running",true);
      }
      @Test(groups = "Reg")
      public void C() 
      {
          Reporter.log("TC C is Running",true);
      }
      @Test
      public void A() 
      {
          Reporter.log("TC A is Running",true);
      }
      @Test(groups = "San")
      public void D() 
      {
          Reporter.log("TC D is Running",true);
      }
}