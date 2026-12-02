package Assertions;

import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertClass {

    @Test
    public void ValidateUsername() {
        SoftAssert soft = new SoftAssert();  // ✅ Use TestNG SoftAssert

        String actUN = "Swati123";
        String ExpUN = "Swati123";

        soft.assertEquals(actUN, ExpUN, "Act and Exp Are not Matching , Ver Is Failed");
        Reporter.log("Ver 1 is Passed , Exp And Actual Are Matching", true);

        int no = 120;
        int no1 = 120;
        soft.assertNotEquals(no, no1, "No and No1 are Matching , Ver is Failed");
        Reporter.log("Ver2 is Passed < Both Are Not Matching ", true);

        boolean sta = true;
        soft.assertTrue(sta, "Its not True , So ver is Failed");
        Reporter.log("Ver3 is passed , its true", true);

        String name = null;
        soft.assertNull(name);
        Reporter.log("Ver 4 is Passed ,", true);

        soft.assertAll();  // ✅ Must call at end
    }

    @Test
    public void Test2() {
        SoftAssert soft = new SoftAssert();  // ✅ New object per test

        boolean a = false;
        soft.assertFalse(a);
        Reporter.log("Ver 5 is Passed ", true);

        soft.assertAll();
    }
}
