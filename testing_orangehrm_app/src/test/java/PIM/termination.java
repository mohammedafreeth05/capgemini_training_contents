package PIM;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import login_logout.login_logout_code;

public class termination extends login_logout_code{
	@Test
	public void termination() {
		driver.findElement(By.partialLinkText("PIM")).click();
		driver.findElement(By.xpath("//span[.='Configuration ']/../span/i")).click();
	}
}
