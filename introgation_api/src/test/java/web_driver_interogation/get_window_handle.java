package web_driver_interogation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class get_window_handle {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.google.com/");
	Thread.sleep(2000);
	
	System.out.println(driver.getWindowHandle());
	
	driver.navigate().refresh();
	
	System.out.println(driver.getWindowHandle());
	
	driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	
	System.out.println(driver.getWindowHandle());
	
	driver.quit();
}
}
