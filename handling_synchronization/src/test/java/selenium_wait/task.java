package selenium_wait;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class task {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		String yid=" ";
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		String pid=driver.getWindowHandle();
		driver.findElement(By.linkText("Facebook")).click();
		driver.findElement(By.linkText("Twitter")).click();
		driver.findElement(By.linkText("YouTube")).click();
		Set<String> allids=driver.getWindowHandles();
		allids.remove(pid);
		for(String childid:allids) {
			driver.switchTo().window(childid);
			if(driver.getTitle().equals("nopCommerce - YouTube"))
				yid=childid;
		}
		driver.switchTo().window(yid);
		driver.findElement(By.linkText("Online nopCommerce meetup. eCommerce SEO 101: A Guide for Online Store Owners with Ethan Lazuk")).click();
		for(String childid:allids) {
			driver.switchTo().window(childid);
			if(driver.getTitle().equals("www.facebook.com")) 
				driver.close();
			else if(driver.getTitle().equals("nopCommerce (@nopCommerce) / X"))
				driver.close();
		}
		
		
	}

}
