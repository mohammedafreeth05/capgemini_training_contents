package practise;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameter;
import com.beust.jcommander.Parameters;

public class cross_browser_exec {
	WebDriver driver=null;
	@Test
	@BeforeSuite
	public void beforesuite() {
		Reporter.log("suite done",true);
	}
	@BeforeTest
	public void beforetest() {
		Reporter.log("test done",true);
	}
	@org.testng.annotations.Parameters("browser")
	@BeforeClass
	public void beforeclass(String browser) {
		if(browser.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		
	}

	
	@AfterSuite
	public void aftersuite() {
		Reporter.log("after suite done",true);
	}
	
	
	@AfterTest
	public void aftertest() {
		Reporter.log("after test done",true);
	}
	
	@AfterClass
	public void afterclass() {
		Reporter.log("after class done",true);
	}
}
