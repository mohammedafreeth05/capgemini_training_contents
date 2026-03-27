import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class test1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(4000);
		
		WebElement link=driver.findElement(By.xpath("//a[.='OrangeHRM, Inc']"));
		String pid=driver.getWindowHandle();
		link.click();
		
		Set<String> allid=driver.getWindowHandles();
		allid.remove(pid);
		for(String childid:allid)
			driver.switchTo().window(childid);
		
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		Thread.sleep(3000);
		driver.close();
		Thread.sleep(3000);
		driver.switchTo().window(pid);
		Thread.sleep(2000);
		driver.quit();
	}

}
