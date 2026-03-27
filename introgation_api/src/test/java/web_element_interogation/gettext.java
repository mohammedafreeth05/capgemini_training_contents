package web_element_interogation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class gettext {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.xpath("//div[@class='column follow-us']")).getText()); 
		//all child's visible text will be printed as the current element don't have visible text
		System.out.println(driver.findElement(By.xpath("//a[@class='nivo-imageLink']")).getText());
		//nothing will be printed as there are no visible text in the current element and child elements 
		driver.quit();
	}

}
