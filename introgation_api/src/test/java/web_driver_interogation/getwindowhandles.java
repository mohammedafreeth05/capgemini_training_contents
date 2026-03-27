package web_driver_interogation;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getwindowhandles {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
	Thread.sleep(2000);
	
	System.out.println(driver.getWindowHandle());
	
	driver.findElement(By.xpath("//button[.='view more'][1]")).click();
	Thread.sleep(2000);
	
	Set<String> allids=driver.getWindowHandles();
	for(String temp:allids)
	System.out.println(temp);
	Thread.sleep(2000);
	
	driver.quit();
}
}
