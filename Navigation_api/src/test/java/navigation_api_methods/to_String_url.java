package navigation_api_methods;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class to_String_url {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	
	driver.manage().window().maximize();
	
	//navigate to google
	driver.navigate().to("https://www.google.com/");//internally get method is called
	Thread.sleep(2000);
	
	
	//navigate to youtube
	driver.navigate().to("https://www.youtube.com/");
	Thread.sleep(2000);
	
	//navigate to wikipidea
	driver.navigate().to("https://www.wikipedia.org/");
	Thread.sleep(2000);
	
	driver.quit();
}
}
