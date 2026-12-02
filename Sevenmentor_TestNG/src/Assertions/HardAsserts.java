package Assertions;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class HardAsserts {
	@Test
	  public void f() 
	  {
	      String CT1 = "Pune";
	      String CT2 = "Pune";
	      String CT3 = "Nashik";
	      
	      
	      Assert.assertEquals(CT1,CT3  ,"CT1 and CT2 are not Matching , Ver is Failed");
	      Reporter.log("Ver1 is Passed", true);
	      
	      int a = 100;
	      int b = 200;
	      Assert.assertNotEquals(a , b , "Both Are Matching , Ver2 is Failed");
	      Reporter.log("Ver2 is Passed ", true);
	      
	      boolean sta1 = true;
	      Assert.assertTrue(sta1 , "Ver3 is failed , Got False");
	      Reporter.log("Ver 3 is Passed "  , true);
	  }
	  @Test
	  public void M() 
	  {
	     boolean  St1 = false;
	     
	     Assert.assertFalse(St1 , "Ver is Failed , coz got true");
	     Reporter.log("Ver 4 is Passed , " , true);
	     
	     
	     String Htr= "Pan";
	     
	     Assert.assertNull(Htr, "Ver is Failed ");
	     Reporter.log("Ver 5 is Passed ", true);
	     
	     
	     String nn = "Viram";
	     Assert.assertNotNull(nn,"Ver 6 is failed , coz of getting null");
	  
	     Reporter.log("Ver 6 is Passed , " , true);
	     
	     
	    // Assert.fail();
	  }
}
