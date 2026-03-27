package javascript_executor_methods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practise_scroll_into {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://doodles.google/");
		Thread.sleep(2000);
		//by using scroll into view
		
		WebElement vid=driver.findElement(By.cssSelector("form[class='quiz-box']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true)",vid);
		Thread.sleep(2000);
		js.executeScript("arguments[0].scrollIntoView(false)",vid);
		Thread.sleep(2000);
		js.executeScript("arguments[0].scrollIntoView()",vid);
		Thread.sleep(2000);
		driver.quit();
	}

}
