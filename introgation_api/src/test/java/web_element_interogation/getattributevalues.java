package web_element_interogation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getattributevalues {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		//locate search text field
		WebElement searchbtn=driver.findElement(By.id("small-searchterms"));
		
		System.out.println(searchbtn.getAttribute("id"));//small-searchterms
		System.out.println(searchbtn.getDomAttribute("id"));//small-searchterms
		System.out.println(searchbtn.getDomProperty("id"));//small-searchterms
		
		System.out.println(searchbtn.getAttribute("value"));//Search store
		System.out.println(searchbtn.getDomAttribute("value"));//Search store
		System.out.println(searchbtn.getDomProperty("value"));//Search store
		
		searchbtn.sendKeys("mobiles");
		
		System.out.println(searchbtn.getAttribute("value"));//mobiles
		System.out.println(searchbtn.getDomAttribute("value"));//Search store
		System.out.println(searchbtn.getDomProperty("value"));//mobiles
		
		driver.quit();
	}

}
