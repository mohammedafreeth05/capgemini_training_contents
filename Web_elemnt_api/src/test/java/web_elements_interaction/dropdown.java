package web_elements_interaction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class dropdown {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demo.automationtesting.in/Register.html");
	Thread.sleep(2000);
	
	driver.findElement(By.id("Skills")).click();
	Thread.sleep(2000);
	
	driver.findElement(By.cssSelector("option[value='C']")).click();
	Thread.sleep(2000);
	
	driver.findElement(By.id("Skills")).click();
	Thread.sleep(2000);
	
	driver.quit();
}
}
