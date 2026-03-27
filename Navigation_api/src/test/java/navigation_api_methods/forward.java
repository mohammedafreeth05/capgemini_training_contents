package navigation_api_methods;

import java.net.MalformedURLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class forward {
	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		//navigate to amazon
		driver.get("https://www.amazon.com/");
		Thread.sleep(2000);
		
		//navigate to youtube
		driver.navigate().to("https://www.youtube.com/");
		Thread.sleep(2000);
		
		//back to amazon
		driver.navigate().back();
		Thread.sleep(2000);
		
		//forward to youtube
		driver.navigate().forward();
		Thread.sleep(2000);
		
		driver.quit();
		
}
}
