package web_elements_interaction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class textfield {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demo.automationtesting.in/Register.html");
	Thread.sleep(2000);
	
	WebElement firstname=driver.findElement(By.xpath("//input[@placeholder='First Name']"));
	firstname.sendKeys("Naveen");
	
	driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys("Kumar");
	Thread.sleep(2000);
	
	firstname.clear();
	Thread.sleep(2000);
	
	firstname.sendKeys("Gay");
	Thread.sleep(2000);
	driver.quit();
}
}
