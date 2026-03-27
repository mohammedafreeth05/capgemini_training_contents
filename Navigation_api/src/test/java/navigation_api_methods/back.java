package navigation_api_methods;

import java.net.MalformedURLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class back {
	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		//navigate to amazon
		driver.get("https://www.amazon.com/");
		Thread.sleep(2000);
		
		//navigate to youtube
		driver.navigate().to("https://www.youtube.com/");
		Thread.sleep(2000);
		
		//back to amazon and verify
		driver.navigate().back();
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		
		driver.quit();
}
}