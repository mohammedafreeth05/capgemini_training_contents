package extent_reports;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.orangehrm.selenium_ui.objectrepository.loginpage;

import generic_utility.FileUtility;
import generic_utility.webdriverutility;

public class login_test_report {
@Test
public void login() throws IOException {
	ExtentReports extent=new ExtentReports();
	
	ExtentSparkReporter spark=new ExtentSparkReporter("./reports/login_report.html");
	extent.attachReporter(spark);
	ExtentTest test=extent.createTest("login test");
	
	WebDriver driver=new ChromeDriver();
	webdriverutility wdu=new webdriverutility(driver);
	FileUtility fu=new FileUtility();
	loginpage lp=new loginpage(driver);
	wdu.configmaximizedbrowser();
	wdu.handlingImplicitTimeout(20);
	
	String url=fu.getPropertyKeyValue("url");
	String un=fu.getPropertyKeyValue("username");
	String pass=fu.getPropertyKeyValue("password");
	
	//navigate
	wdu.enterUrl(url);
	String currurl=driver.getCurrentUrl();
	Assert.assertEquals(currurl, "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//	test.log(Status.INFO, "Navigated to application");
//	test.info("Navigated to application");
	lp.login(un, pass);
	String currurl2=driver.getCurrentUrl();
	Assert.assertEquals(currurl2, "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
//	test.log(Status.PASS,"login success");
//	test.pass("login success");
	extent.flush();
}
}
