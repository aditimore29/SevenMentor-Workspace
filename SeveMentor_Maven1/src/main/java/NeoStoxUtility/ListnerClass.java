package NeoStoxUtility;

import java.awt.event.ItemListener;
import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class ListnerClass extends Base implements ITestListener{
	@Override
    public void onStart(ITestContext context) 
    {
        Reporter.log("Welcome To Testing " , true);
    }
@Override
    public void onFinish(ITestContext context)
    {
        Reporter.log("Thank You " , true);
    }
     @Override
    public void onTestSuccess(ITestResult result)
    {
      String value = result.getName();
        Reporter.log("TC " +value+" is Passed SuccessFully ", true);
    }
      @Override
    public void onTestFailure(ITestResult result)
    {

    Reporter.log("TC " +result.getName()+" failed ", true);
    try {
		utility.takeScreenshot(driver, result.getName());
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}

    }
    @Override
    public void onTestSkipped(ITestResult result) 
    {
        String value = result.getName();
        Reporter.log(value+"is Skipped , Kindly Check" , true);
    }
    
    @Override
    public void onTestStart(ITestResult result)
    {
        String value = result.getName();
        Reporter.log(value+" is Running", true);
    }

}
