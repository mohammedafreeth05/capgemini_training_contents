package manage_methods;



import org.openqa.selenium.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class window_methods {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	Thread.sleep(2000);
	driver.manage().window().maximize();
	Thread.sleep(2000);    
	
	driver.manage().window().minimize();
	Thread.sleep(2000);
	
	driver.manage().window().fullscreen();
	
	System.out.print( driver.manage().window().getSize());
	Thread.sleep(2000);
	
	Dimension dim=new Dimension(900,500);
	driver.manage().window().setSize(dim);
	Thread.sleep(2000);
	
	System.out.print( driver.manage().window().getSize());
	Thread.sleep(2000);
	
	System.out.print(driver.manage().window().getPosition());
	driver.manage().window().maximize();
	Thread.sleep(2000);
	
	System.out.print(driver.manage().window().getPosition());
	Thread.sleep(2000);
	
	Point p=new Point(-99, -9);
	driver.manage().window().setPosition(p);
	driver.manage().window().setPosition(new Point(99, 44));
}
}
