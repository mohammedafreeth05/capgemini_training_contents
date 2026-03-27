package web_elements_interaction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkbox {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demo.automationtesting.in/Register.html");
	Thread.sleep(2000);
	
	WebElement chck1=driver.findElement(By.id("checkbox1"));
	chck1.click();
	driver.findElement(By.id("checkbox2")).click();
	driver.findElement(By.id("checkbox3")).click();
	Thread.sleep(2000);
	
	chck1.click();
	driver.findElement(By.id("checkbox2")).click();
	driver.findElement(By.id("checkbox3")).click();
	Thread.sleep(2000);
	
	driver.quit();
}
}
