package practise;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.WebElementToJsonConverter;
import org.testng.Reporter;
import org.testng.annotations.Test;

import baseclass.baseclass;

public class addtocart extends baseclass {
	

	
	@Test(priority =1)
	public void addtocartmethod() throws InterruptedException {
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
		driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();
		driver.findElement(By.id("shopping_cart_container")).click();
		
		//verification
		String title="";
		List<WebElement> items= driver.findElements(By.cssSelector("[class='cart_item']"));
		for(WebElement item:items) {
			title+=item.getText();
		}
		if(title.contains("Sauce Labs Backpack") && title.contains("Sauce Labs Bolt T-Shirt")) {
			Reporter.log("sir method verified ",true);
		}
		else {
			Reporter.log("sir method not success ",true);
		}
			
		String prod1 = driver.findElement(By.xpath("(//div[@class='inventory_item_name'])[1]")).getText();
		String prod2=driver.findElement(By.xpath("(//div[@class='inventory_item_name'])[2]")).getText();
		if(prod1.equals("Sauce Labs Backpack") && prod2.equals("Sauce Labs Bolt T-Shirt"))
			Reporter.log("successfully added",true);
		driver.quit();
	}
	
}
