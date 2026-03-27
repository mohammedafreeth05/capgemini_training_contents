package web_element_interogation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isselected {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	WebElement radio= driver.findElement(By.id("pollanswers-2"));
	System.out.println("is ui clicked:"+radio.isSelected());
	radio.click();
	System.out.println("is ui clicked:"+radio.isSelected());
	driver.quit();
}
}
