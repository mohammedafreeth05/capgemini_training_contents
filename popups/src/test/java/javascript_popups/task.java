package javascript_popups;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class task {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input")).sendKeys("dresses",Keys.ENTER);
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//img[@class='img-responsive'])[1]")).click();
		Thread.sleep(2000);
		
		Set<String> allids=driver.getWindowHandles();
		String parentid=driver.getWindowHandle();
		allids.remove(parentid);
		for(String childid:allids) 
			driver.switchTo().window(childid);
		
		driver.findElement(By.xpath("//span[@class='myntraweb-sprite pdp-notWishlistedIcon sprites-notWishlisted pdp-flex pdp-center ']")).click();
		Thread.sleep(2000);
		
		driver.quit();
	}

}
