package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class assign1 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	Thread.sleep(3000);
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123",Keys.ENTER);
	Thread.sleep(3000);
	driver.findElement(By.xpath("//span[.='Recruitment']")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
	Thread.sleep(3000);
	driver.findElement(By.name("firstName")).sendKeys("Naveen");
	Thread.sleep(3000);
	driver.findElement(By.name("lastName")).sendKeys("Kumar");
	Thread.sleep(3000);
	driver.findElement(By.xpath("//input[@placeholder='Type here']")).sendKeys("naveen@gmail.com");
	Thread.sleep(3000);
	driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")).click();
	
}
}
