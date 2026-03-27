package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class startswith {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//input[starts-with(@id,'g')]")).sendKeys("Toys");
		driver.findElement(By.xpath("//button[contains(@id,'gh-search-btn')]")).click();
	}
	
}
