package invocation_count;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class invocationtest {
	WebDriver driver=null;
	@Test(priority = 0,invocationCount = 50)
	public void login() throws InterruptedException {
		ChromeOptions copt=new ChromeOptions();
		copt.addArguments("--incognito");
		copt.addArguments("--headless");
		driver=new ChromeDriver(copt);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce",Keys.ENTER);
	
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.id("logout_sidebar_link")).click();
		//Thread.sleep(2000);
		driver.quit();
	}
}
