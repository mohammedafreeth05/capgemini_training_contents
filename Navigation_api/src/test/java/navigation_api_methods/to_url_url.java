package navigation_api_methods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class to_url_url {
	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		//navigate to amazon
		driver.get("https://www.amazon.com/");
		Thread.sleep(2000);
		
		//navigate to flipkart
		URL url1=new URL("https://www.flipkart.com/");
		driver.navigate().to(url1);
		Thread.sleep(2000);
		
		//navigate to zomato
		driver.navigate().to(new URL("https://www.zomato.com/"));
		Thread.sleep(2000);
		
		driver.quit();
}
}