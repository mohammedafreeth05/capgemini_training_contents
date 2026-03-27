package web_driver_interogation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class url {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/login");
	Thread.sleep(2000);
	
	String ur=driver.getCurrentUrl();
	if(ur.equals("https://demowebshop.tricentis.com/login")) {
		System.out.println("Matched");
	}
	else
		System.out.println("not match");
	Thread.sleep(2000);
	
	driver.quit();
	
}
}