package selenium_wait;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class practise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/pageLoad?sublist=0");
		driver.findElement(By.linkText("Open In New Tab")).click();
		Set<String> allid=driver.getWindowHandles();
		String pid=driver.getWindowHandle();
		allid.remove(pid);
		for(String childid:allid)
			driver.switchTo().window(childid);
		driver.findElement(By.id("email")).sendKeys("naveen@gmail.com");
		
		driver.quit();
		}

}
