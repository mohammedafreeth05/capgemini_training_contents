package javascript_executor_methods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class action_on_disabled_element {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.oracle.com/java/technologies/javase-jdk25-doc-downloads.html");
		driver.findElement(By.cssSelector("a[class='license-link icn-download-locked']")).click();
		Thread.sleep(2000);
		WebElement disablebtn=driver.findElement(By.cssSelector("a[class='download-file icn-download']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()",disablebtn);
		
		driver.quit();
	}

}
