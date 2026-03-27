package generic_utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extends_Report_utility {
	public static ExtentReports extent;
	
	public static ExtentReports getExtentInstance() {
		if(extent==null) {
			ExtentSparkReporter spark=new ExtentSparkReporter("./reports/test_result.html");
			
			//Reporterconfig
			spark.config().setReportName("UI Automation Report");
			spark.config().setDocumentTitle("Test Results");
			extent=new ExtentReports();
			extent.attachReporter(spark);
			extent.setSystemInfo("Automation Tester", "Mohammed Afreeth B");
			extent.setSystemInfo("UI_Automation_Framework", "Selenium+TestNG");
			
		}
		return extent;
	}
}
