package extent_reports;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class learning_Extent_Reports {
@Test
public void practise() {
	//create a new test
	ExtentReports test=new ExtentReports();
	
	//create a reporter
	ExtentSparkReporter spark=new ExtentSparkReporter("./reports/sample_report.html");
	test.attachReporter(spark);
	
	ExtentTest ref=test.createTest("Sample Test");
	//logging
	ref.info("--Started test execution--");
	ref.pass("--test has passed--");
	ref.fail("--test has failed--");
	//write the report
	test.flush();
}
}
