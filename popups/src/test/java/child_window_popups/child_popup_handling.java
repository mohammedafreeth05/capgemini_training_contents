package child_window_popups;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class child_popup_handling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//h2[.='Laptop']/..//button")).click();
		Set<String> allids=driver.getWindowHandles();
		
		String parentid=driver.getWindowHandle();
		allids.remove(parentid);
		for(String childid:allids) 
			driver.switchTo().window(childid);
		
		WebElement addtocart=driver.findElement(By.tagName("button"));
		addtocart.click();
		addtocart.click();
		WebElement cart=driver.findElement(By.xpath("//*[local-name()='svg']"));
		cart.click();
		Thread.sleep(2000);
		
		WebElement cartlist=driver.findElement(By.tagName("h2"));
		if(cartlist.isDisplayed()) {
			System.out.println("pass");
		}
		else
			System.out.println("fail");
		
		Thread.sleep(2000);
		
		driver.quit();
	}

}
