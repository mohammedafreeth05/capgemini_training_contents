package assertion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class practise {
	@Test
	public void test() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123",Keys.ENTER);
		
		String expectedURL="https://opensource-demo.orangehrmlive.com/web/index.php/dasboard/index";
		String actualURL=driver.getCurrentUrl();
		
		//hard assertion
		
//		Assert.assertEquals(actualURL,expectedURL);//pass
//		if(actualURL.equals(expectedURL)) {
//			System.out.println("Login sucess");
//		}
//		else {
//			System.out.println("Login Fail");
//		}
		
		//soft assertion
		
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(actualURL,expectedURL);//fail
		
		if(actualURL.equals(expectedURL)) {
			System.out.println("Login sucess");
		}
		else {
			System.out.println("Login Fail");
		}
		sa.assertAll();
		driver.quit();

	}
}
