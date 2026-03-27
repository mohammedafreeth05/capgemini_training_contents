package PIM;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import login_logout.login_logout_code;

public class add_employee extends login_logout_code{

	@Test
	public void addemployee() throws InterruptedException {
		driver.findElement(By.partialLinkText("PIM")).click();
		driver.findElement(By.cssSelector("[class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
		driver.findElement(By.name("firstName")).sendKeys("Naveen");
		driver.findElement(By.name("middleName")).sendKeys("Kumar");
		driver.findElement(By.name("lastName")).sendKeys("K");
		driver.findElement(By.xpath("//label[.='Employee Id']/../../div/input")).sendKeys("1");
		driver.findElement(By.xpath("//p[.='Create Login Details']/../div/label/span")).click();
		driver.findElement(By.xpath("//label[.='Username']/../../div/input")).sendKeys("naveen");
		driver.findElement(By.xpath("//label[.='Password']/../../div/input")).sendKeys("naveen@123");
		driver.findElement(By.xpath("//label[.='Confirm Password']/../../div/input")).sendKeys("naveen@123");
		driver.findElement(By.cssSelector("[class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")).click();
		driver.findElement(By.partialLinkText("Admin")).click();
		Thread.sleep(3000);
//		driver.findElement(By.xpath("//button[@class='oxd-icon-button' and @fdprocessedid='0yotfd']")).click();
		Actions act=new Actions(driver);
		driver.findElement(By.xpath("//label[.='Username']/../../div/input")).sendKeys("naveen");
		WebElement empname=driver.findElement(By.cssSelector("input[placeholder='Type for hints...']"));
		empname.sendKeys("Naveen Kumar K");
		Thread.sleep(5000);
		act.click(empname).pause(1000).sendKeys(Keys.ARROW_DOWN,Keys.ENTER).perform();
		WebElement role=driver.findElement(By.xpath("//div[.='User Role']/../div/div[@class='oxd-select-wrapper']/div"));
		act.click(role).pause(1000).sendKeys(Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ENTER).perform();
		WebElement status=driver.findElement(By.xpath("//div[.='Status']/../div/div[@class='oxd-select-wrapper']/div"));
		act.click(status).pause(1000).sendKeys(Keys.ARROW_DOWN,Keys.ENTER).perform();
		Thread.sleep(3000);
		driver.findElement(By.cssSelector("button[class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")).click();
		Thread.sleep(3000);
		
	}

}
