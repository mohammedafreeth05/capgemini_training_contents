package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class assign2 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui/duplicate");
	Thread.sleep(3000);
	driver.findElement(By.xpath("//label[.='Samsung']/..//input")).click();
	driver.findElement(By.xpath("//label[.=' RedMi ']/..//input")).click();
	}
}
