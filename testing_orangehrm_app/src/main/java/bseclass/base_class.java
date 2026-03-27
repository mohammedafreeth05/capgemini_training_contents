package bseclass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.orangehrm.selenium_ui.objectrepository.addemployeepage;
import com.orangehrm.selenium_ui.objectrepository.dashboardpage;
import com.orangehrm.selenium_ui.objectrepository.loginpage;
import com.orangehrm.selenium_ui.objectrepository.logoutpage;
import com.orangehrm.selenium_ui.objectrepository.pimpage;
import com.orangehrm.selenium_ui.objectrepository.recruitmentpage;
import com.orangehrm.selenium_ui.objectrepository.terminationpage;

public class base_class {
public FileInputStream fi;
public Properties prop;
public WebDriver driver;
public loginpage lp=null;
public dashboardpage dp=null;
public recruitmentpage rp=null;
public  addemployeepage ap=null;
public logoutpage loop=null;
public terminationpage tp=null;
public pimpage pp=null;
	@BeforeSuite
	public void beforesuite() {
		Reporter.log("suite done",true);
	}
	@BeforeTest
	public void beforetest() {
		Reporter.log("test done",true);
	}
	@BeforeClass
	public void beforeclass() throws IOException {
		fi=new FileInputStream("./src/main/java/orangehrm_common_data/commondata.properties");
		prop=new Properties();
		prop.load(fi);
		
		String Browser=prop.getProperty("browser");
		if(Browser.contains("chrome"))
			driver=new ChromeDriver();
		else if(Browser.contains("firefox"))
			driver=new FirefoxDriver();
		else if(Browser.contains("edge"))
			driver=new EdgeDriver();
		
		// driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 lp=new loginpage(driver);
		 dp=new dashboardpage(driver);
		 rp=new recruitmentpage(driver);
		 ap=new addemployeepage(driver);
		 loop=new logoutpage(driver);
		 tp=new terminationpage(driver);
		 pp=new pimpage(driver);
	}
	@BeforeMethod
	public void beforemethod() throws IOException {
		
		
//		String URL=prop.getProperty("url");
//		String Browser=prop.getProperty("browser");
		String UN=prop.getProperty("username");
		String PASS=prop.getProperty("password");
		
		
		lp.login(UN,PASS);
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
		driver.quit();
		Reporter.log("after class done",true);
	}
	@AfterMethod
	public void aftermethod() throws InterruptedException {
		loop.logout();
	}
	

}
