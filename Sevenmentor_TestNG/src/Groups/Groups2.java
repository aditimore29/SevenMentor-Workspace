package Groups;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Groups2 {
    @Test(groups = "San")
      public void Z() 
      {
          Reporter.log("TC Z is Running",true);
      }
      @Test(groups = "Reg")
      public void P() 
      {
          Reporter.log("TC P is Running",true);
      }
      @Test(groups = "San")
      public void M() 
      {
          Reporter.log("TC M is Running",true);
      }
      @Test(groups = "Reg")
      public void U() 
      {
          Reporter.log("TC U is Running",true);
      }
      @Test(groups = "San")
      public void L() 
      {
          Reporter.log("TC L is Running",true);
      }
      @Test(groups = "Reg")
      public void S() 
      {
          Reporter.log("TC S is Running",true);
      }
}