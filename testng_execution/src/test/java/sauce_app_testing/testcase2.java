package sauce_app_testing;

import static org.testng.Assert.assertEquals;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class testcase2 {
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
	public void sort() {
		WebElement drop=driver.findElement(By.cssSelector("[class='product_sort_container']"));
		Actions act=new Actions(driver);
		act.click(drop).pause(1000).sendKeys(Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ENTER).perform();
		driver.findElement(By.id("add-to-cart-sauce-labs-onesie")).click();
	}
	@Test(dependsOnMethods = "sort")
	public void verifycart() {
		driver.findElement(By.id("shopping_cart_container")).click();
		String prod = driver.findElement(By.xpath("(//div[@class='inventory_item_name'])[1]")).getText();
		assertEquals(prod,"Sauce Labs Onesie");
		Reporter.log("product verified successfully",true);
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
	public void verifycheckout() {
		String actual_prodname=driver.findElement(By.cssSelector("[class='inventory_item_name']")).getText();
		String expected_prodname="Sauce Labs Onesie";
		assertEquals(actual_prodname,expected_prodname);
		Reporter.log("order summary verified",true);
		driver.findElement(By.id("finish")).click();
	}
	@Test(dependsOnMethods = "verifycheckout")
	public void logout() {
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.id("logout_sidebar_link")).click();
		driver.quit();
	}
}
