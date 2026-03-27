package select_class_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class is_multiple {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		Thread.sleep(2000);
		Select sel1=new Select(driver.findElement(By.id("oldSelectMenu"))) ;
		System.out.println(sel1.isMultiple());
		
		Select sel2=new Select(driver.findElement(By.id("cars"))) ;
		System.out.println(sel2.isMultiple());
		Thread.sleep(2000);
		
		driver.quit();
	}

}
