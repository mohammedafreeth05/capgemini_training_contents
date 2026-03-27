package generic_utility;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class listenersImplementation implements ITestListener{
	ExtentReports extent=new ExtentReports();
	ExtentSparkReporter spark=new ExtentSparkReporter("./reports/test_result.html");
	ExtentTest test;
	WebDriver driver;
	@Override
	public void onTestStart(ITestResult result) {
		test=extent.createTest(result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.pass("test status: passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test.fail("test status:failed");
		test.fail(result.getThrowable());
		screenshot_utility sc=new screenshot_utility();
		try {
		sc.captureScreenshot(driver, result.getMethod().getMethodName());
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		test.skip("test status:skip");
	}

	


	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
	
}