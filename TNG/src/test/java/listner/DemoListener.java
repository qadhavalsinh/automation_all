package listner;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


public class DemoListener implements ITestListener {
	
	@Override
	public void onStart(ITestContext context) {
		System.out.println("test run started");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("test finished");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("test skipped");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("test failed");
	}


}
