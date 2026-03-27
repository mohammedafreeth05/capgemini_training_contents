package login_logout;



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
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class login_logout_code {
protected WebDriver driver =null;
	
	@BeforeSuite
	public void beforesuite() {
		Reporter.log("before suite done",true);
	}
	@BeforeTest
	public void beforetest() {
		Reporter.log("before test done",true);
	}
	@BeforeClass
	public void beforeclass() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123",Keys.ENTER);
		
		Reporter.log("login success",true);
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
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']/i")).click();
		driver.findElement(By.partialLinkText("Logout")).click();
		Reporter.log("after class done",true);
	}
	
}
