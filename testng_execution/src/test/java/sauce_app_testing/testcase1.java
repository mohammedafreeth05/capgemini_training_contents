package sauce_app_testing;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class testcase1 {
	WebDriver driver=null;
	@Test(priority = 0)
	public void login() {
		ChromeOptions copt=new ChromeOptions();
		copt.addArguments("--incognito");
		driver=new ChromeDriver(copt);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce",Keys.ENTER);
	}
	@Test(dependsOnMethods = "login")
	public void validatepage() {
		String expectedurl="https://www.saucedemo.com/inventory.html";
		String actualurl=driver.getCurrentUrl();
		Assert.assertEquals(expectedurl,actualurl);
		Reporter.log("Login success",true);
		
	}
	@Test(dependsOnMethods = "login")
	public void addprod() {
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
		driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
	}
	@Test(dependsOnMethods = "addprod")
	public void verifycart() {
		driver.findElement(By.id("shopping_cart_container")).click();
		String prod1 = driver.findElement(By.xpath("(//div[@class='inventory_item_name'])[1]")).getText();
		String prod2=driver.findElement(By.xpath("(//div[@class='inventory_item_name'])[2]")).getText();
		assertEquals(prod1,"Sauce Labs Backpack");
		assertEquals(prod2,"Sauce Labs Bike Light");
		Reporter.log("products verified successfully",true);
	}
	@Test(dependsOnMethods = "verifycart")
	public void checkout() {
		driver.findElement(By.id("checkout")).click();
		driver.findElement(By.id("first-name")).sendKeys("Naveen");
		driver.findElement(By.id("last-name")).sendKeys("Kumar");
		driver.findElement(By.id("postal-code")).sendKeys("123456");
		driver.findElement(By.id("continue")).click();
	}
	@Test(dependsOnMethods = "checkout")
	public void verifyprice() {
		String total=driver.findElement(By.cssSelector("[class='summary_total_label']")).getText();
		assertEquals(total,"Total: $43.18");
		Reporter.log("Price verified successfully",true);
		driver.findElement(By.id("finish")).click();
	}
	@Test(dependsOnMethods = "verifyprice")
	public void logout() {
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.id("logout_sidebar_link")).click();
		driver.quit();
	}
}
