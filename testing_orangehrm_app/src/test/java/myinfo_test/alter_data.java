package myinfo_test;



import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import login_logout.login_logout_code;

public class alter_data extends login_logout_code{
	@Test
	public void alterdata() throws InterruptedException {
		driver.findElement(By.partialLinkText("My Info")).click();
		
		Thread.sleep(5000);
		WebElement fn=driver.findElement(By.name("firstName"));
//		Actions act=new Actions(driver);
		fn.sendKeys(Keys.CONTROL+"a",Keys.BACK_SPACE);
		fn.sendKeys("my name");
		
	}
}
