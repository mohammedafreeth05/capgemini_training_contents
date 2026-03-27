package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class by_surroundings {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(3000);
	driver.findElement(By.xpath("//a[.='Build your own computer']/../..//input[@class='button-2 product-box-add-to-cart-button']")).click();
//	driver.findElement(By.xpath("//a[.='Build your own computer']/../..//input")).click(); this also works
}
}
