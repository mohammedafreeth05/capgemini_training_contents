package baseclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class baseclass {
	protected WebDriver driver =null;
	
	@BeforeSuite
	public void beforesuite() {
		Reporter.log("suite done",true);
	}
	@BeforeTest
	public void beforetest() {
		Reporter.log("test done",true);
	}
	@BeforeClass
	public void beforeclass() {
		ChromeOptions opt=null;
		opt=new ChromeOptions();
		opt.addArguments("--incognito");
		driver=new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce",Keys.ENTER);
		
		//verification
		if(driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
		Reporter.log("login success",true);
		else
		Reporter.log("login fail",true);
		Reporter.log("before class done",true);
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
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.id("logout_sidebar_link")).click();

		
		driver.quit();
		Reporter.log("after class done",true);
	}
	

}
