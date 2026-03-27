package assertion;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class demohardassert {
	@Test
	public void testMethod() {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/?hl=in");
		String expectedTitle="Google";
		String actualTitle=driver.getTitle();
		
		//hard assertion equals(method1)
		Assert.assertEquals(actualTitle,expectedTitle);//pass
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("Pass");
		}
		else {
			System.out.println("Fail");
		}
		Assert.assertEquals(actualTitle.equals(expectedTitle),true);//pass
//		Assert.assertEquals(actualTitle.equals(expectedTitle),false);//fail
		//hard assertion equals(method2)
		assertEquals(actualTitle,expectedTitle);//pass
		
		//hard assertion true
		Assert.assertTrue(actualTitle.equals(expectedTitle));//pass
//		Assert.assertTrue(false);//fail
		
		//hard assertion false
//		Assert.assertFalse(actualTitle.equals(expectedTitle));//fail
		Assert.assertFalse(false);//pass
	driver.quit();
	}
}
