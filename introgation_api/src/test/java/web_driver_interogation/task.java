package web_driver_interogation;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class task {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//a[.='Facebook']")).click();
	Thread.sleep(2000);
	
//	driver.navigate().back();
	driver.findElement(By.xpath("//a[.='Twitter']")).click();
	Thread.sleep(2000);
	
	Set<String> allids=driver.getWindowHandles();
	for(String temp:allids) {
		driver.switchTo().window(temp);
		System.out.println("title:"+driver.getTitle());
		Thread.sleep(2000);
		System.out.println("id:"+temp);
	}
		
	driver.quit();
	
}
}
