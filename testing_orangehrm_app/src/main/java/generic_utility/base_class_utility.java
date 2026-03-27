package generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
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
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;

import com.orangehrm.selenium_ui.objectrepository.addCandidatePage;
import com.orangehrm.selenium_ui.objectrepository.addemployeepage;
import com.orangehrm.selenium_ui.objectrepository.dashboardpage;
import com.orangehrm.selenium_ui.objectrepository.loginpage;
import com.orangehrm.selenium_ui.objectrepository.logoutpage;
import com.orangehrm.selenium_ui.objectrepository.pimpage;
import com.orangehrm.selenium_ui.objectrepository.recruitmentpage;
import com.orangehrm.selenium_ui.objectrepository.terminationpage;
@Listeners(generic_utility.listenersImplementation.class)
public class base_class_utility {
	public FileInputStream fi;
//	public Properties prop;
	public WebDriver driver;
	FileUtility fiu=new FileUtility();
	webdriverutility wdu;
	loginpage lp;
	logoutpage lop;
	public dashboardpage dp=null;
	public recruitmentpage rp=null;
	public  addemployeepage ap=null;
	public terminationpage tp=null;
	public pimpage pp=null;
	public addCandidatePage acp=null;
		@BeforeSuite
		public void configBeforeSuite() {
			Reporter.log("before suite done",true);
		}
		@BeforeTest
		public void configBeforeTest() {
			Reporter.log("before test done",true);
		}
		@Parameters("BROWSER")
		@BeforeClass
		public void configBeforeClass() throws IOException {
			
			String Browser=fiu.getPropertyKeyValue("browser");
			if(Browser.contains("chrome"))
				driver=new ChromeDriver();
			else if(Browser.contains("firefox"))
				driver=new FirefoxDriver();
			else if(Browser.contains("edge"))
				driver=new EdgeDriver();
			
			wdu=new webdriverutility(driver);
			lop=new logoutpage(driver);
			lp=new loginpage(driver);
			 dp=new dashboardpage(driver);
			 rp=new recruitmentpage(driver);
			 ap=new addemployeepage(driver);
			 tp=new terminationpage(driver);
			 pp=new pimpage(driver);
			 acp=new addCandidatePage(driver);
			wdu.configmaximizedbrowser();
			wdu.handlingImplicitTimeout(30);
			Reporter.log("before class done",true);
		}
		@BeforeMethod
		public void configBeforeMethod() throws IOException {
			
			String URL=fiu.getPropertyKeyValue("url");
			String UN=fiu.getPropertyKeyValue("username");
			String PASS=fiu.getPropertyKeyValue("password");
			
			//login
			wdu.navigateToApplication(URL);
			lp.login(UN,PASS);
			Reporter.log("before method done",true);
		}
		
		@AfterSuite
		public void configAfterSuite() {
			Reporter.log("after suite done",true);
		}
		@AfterTest
		public void configAfterTest() {
			Reporter.log("after test done",true);
		}
		@AfterClass
		public void configAfterClass() {
			wdu.closingBrowserWindow();
			Reporter.log("after class done",true);
		}
		@AfterMethod
		public void configAfterMethod() throws InterruptedException {
			lop.logout();
			Reporter.log("after method done",true);
		}
		

}
