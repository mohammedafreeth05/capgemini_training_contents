package data_provider;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.orangehrm.selenium_ui.objectrepository.loginpage;

public class orange_hrm_login {
	WebDriver driver;
	@DataProvider(name="logindata")
	Object[][] getcredential(){
		return new Object[][] {
			{"Admin","admin123"}
		};
	}
	@Test(dataProvider = "logindata")
	public void login(String un,String pass) {
	driver=new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	loginpage lp=new loginpage(driver);
	lp.login(un, pass);
	driver.quit();
	}
}
