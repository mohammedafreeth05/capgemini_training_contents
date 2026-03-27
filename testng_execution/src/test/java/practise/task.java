package practise;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class task {
	WebDriver driver=null;
	@Test
	@Parameters("browser")
	@BeforeClass
	public void beforeclass(String browser) {
//		ChromeOptions copt=new ChromeOptions();
//		copt.addArguments("--incognito");
//		
//		
//		EdgeOptions eopt=new EdgeOptions();
//		eopt.addArguments("--inprivate");
//		
//		
//		FirefoxOptions fopt=new FirefoxOptions();
//		fopt.addArguments("--private");
		
		
		if(browser.equalsIgnoreCase("opera")) {
//			driver=new Operadr();
		}
		else if(browser.equalsIgnoreCase("brave")) {
			driver=new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		
	}
	@AfterClass
	public void afterclass() {
		Reporter.log("after class done",true);
	}

}
