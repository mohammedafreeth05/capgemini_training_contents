package web_element_interogation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class isenabled {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com/products_page/34");
		Thread.sleep(6000);
		WebElement btn=driver.findElement(By.id("Check"));
		
		System.out.println("is the ui enabled:"+btn.isEnabled());
		
		Thread.sleep(6000);
		
		driver.quit();
	}

}
