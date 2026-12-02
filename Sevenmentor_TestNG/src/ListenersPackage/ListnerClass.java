package ListenersPackage;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListnerClass implements ITestListener{

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		Reporter.log("Welcome to testing",true);
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		Reporter.log("Test case Ending",true);
	}
	
		@Override
		public void onTestSuccess(ITestResult result) {
			// TODO Auto-generated method stub
			String SuccessTestCase = result.getName();
			Reporter.log(SuccessTestCase + "Test Case is passed",true);
		}
		
		@Override
		public void onTestFailure(ITestResult result) {
			// TODO Auto-generated method stub
			String FailTestCase = result.getName();
			Reporter.log(FailTestCase + "Test case is Failed",true);
		}
		
		@Override
		public void onTestSkipped(ITestResult result) {
			// TODO Auto-generated method stub

			String SkippedTestCase = result.getName();
			Reporter.log(SkippedTestCase +"Test case is Skipped",true);
		}
		
		@Override
		public void onTestStart(ITestResult result) {
			// TODO Auto-generated method stub
			String CurrentRunningTC = result.getName();
			Reporter.log(CurrentRunningTC+"Test Case is Running"+true);
		}
}
