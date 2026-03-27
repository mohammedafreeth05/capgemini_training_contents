package javascript_executor_methods;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class action_on_hidden_element {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/reg/?entry_point=login&next=");
		Thread.sleep(2000);

		WebElement gender=driver.findElement(By.xpath("//span[.='Select your gender']"));
		Actions act=new Actions(driver);
		act.click(gender).pause(1000).sendKeys(Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ENTER).perform();
		
		WebElement hiddenbtn=driver.findElement(By.xpath("//input[@id='_r_q_']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].value='Secret'",hiddenbtn);

		Thread.sleep(2000);
		driver.quit();
	}

}
