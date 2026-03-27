package javascript_executor_methods;

import java.awt.Window;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class scroll_by_and_to {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		//by using scroll by
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(2000);
		
		js.executeScript("window.scrollBy(0,500)");
		
		//by using scroll to
		Thread.sleep(2000);
		js.executeScript("window.scrollTo(0,1300)");
		Thread.sleep(2000);
		
		js.executeScript("window.scrollTo(0,200)");
		Thread.sleep(2000);
		
		driver.quit();
	}

}
