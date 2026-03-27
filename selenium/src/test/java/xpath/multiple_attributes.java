package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class multiple_attributes {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
//	driver.get("https://www.ebay.com/");
	Thread.sleep(3000);
//	driver.findElement(By.xpath("//a[contains(.,\"Digital downloads\") and @class]")).click();
//	driver.findElement(By.xpath("//a[.='DIGITAL DOWNLOADS']")).click();
//	driver.findElement(By.xpath("//span[.='Clothing, shoes and accessories']")).click();
	driver.findElement(By.linkText("DIGITAL DOWNLOADS")).click();
}
}
