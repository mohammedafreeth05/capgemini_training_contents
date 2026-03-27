package web_element_interogation;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getlocation {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		WebElement searchbtn=driver.findElement(By.id("twotabsearchtextbox"));
		Point p=searchbtn.getLocation();
		
		System.out.println(p);
		
		System.out.println(p.getX());
		
		System.out.println(p.getY());
		
		System.out.println(p.x);
		
		System.out.println(p.y);
		
		driver.quit();
	}

}
