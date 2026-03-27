package web_element_interogation;



import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getrect {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		WebElement registerlink=driver.findElement(By.linkText("Register"));
		Rectangle tect=registerlink.getRect();
		System.out.println(tect);
		
		System.out.println(tect.getPoint());
		System.out.println(tect.getX());
		System.out.println(tect.getY());
		System.out.println(tect.x);
		System.out.println(tect.y);
		
		System.out.println(tect.getDimension());
		System.out.println(tect.getHeight());
		System.out.println(tect.getWidth());
		System.out.println(tect.height);
		System.out.println(tect.width);
		
		driver.quit();
	}

}
