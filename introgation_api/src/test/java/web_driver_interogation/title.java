package web_driver_interogation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class title {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/login");
	Thread.sleep(2000);
	String title=driver.getTitle();
	if(title.equals("Demo Web Shop. Login")) {
		System.out.println("Matched");
	}
	else
		System.out.println("not match");
	Thread.sleep(2000);
	
	driver.quit();
}
}
