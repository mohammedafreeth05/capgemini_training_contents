package handling_synchronization_methods;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class threadclass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		//sleep(Long millisecs)
		Thread.sleep(2000);
		
		driver.navigate().to("https://www.ebay.com/");
		//sleep(Long millisecs , int nanosecs)
		Thread.sleep(1500,10000);
		
		driver.navigate().to("https://www.shoppersstack.com/");
		//sleep(duration)
		Thread.sleep(Duration.ofSeconds(10));
		
		driver.quit();
	}

}
