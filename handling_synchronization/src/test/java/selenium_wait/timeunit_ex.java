package selenium_wait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class timeunit_ex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		driver.manage().window().maximize();
	//	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
	// this is how we use timeunit instead of duration
		driver.get("https://www.shoppersstack.com/products_page/33");
		
		driver.findElement(By.id("Check Delivery")).sendKeys("123456");
		
		WebElement checkbtn=driver.findElement(By.id("Check"));
		
		wait.until(ExpectedConditions.elementToBeClickable(checkbtn));
		
		checkbtn.click();
		
		driver.quit();
	}

}
