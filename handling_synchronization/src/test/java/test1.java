import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://icehrmpro.gamonoid.com/login.php");
		
		driver.findElement(By.id("username")).sendKeys("ad");
		driver.findElement(By.id("password")).sendKeys("ad",Keys.ENTER);
		System.out.println(driver.findElement(By.cssSelector("div[class='alert alert-danger']")).getText());
		String pid=driver.getWindowHandle();
		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.id("password")).sendKeys("admin",Keys.ENTER);
		
		Set<String> allids=driver.getWindowHandles();
		allids.remove(pid);
		for(String childid:allids) 
			driver.switchTo().window(childid);
		if(driver.getTitle().equals("IceHrm")) {
			System.out.println("Login success");
		}
		else
			System.out.println("Login failed");
		WebElement emp=driver.findElement(By.linkText("Employees"));
		emp.click();
		
		driver.findElement(RelativeLocator.with(By.xpath("//i[@class='fa fa-users']")).below(emp)).click();
		driver.findElement(By.xpath("//a[.='Skills']")).click();
		driver.findElement(By.xpath("//span[.=' Add New']")).click();
		System.out.println(driver.findElement(By.cssSelector("div[class='ant-modal-content']")).isDisplayed()); 
		driver.findElement(By.xpath("//div[@class='ant-space-item']//span[.='Cancel']")).click();

		driver.findElement(By.cssSelector("i[class='caret']")).click();
		driver.findElement(By.linkText("Sign out")).click();
		
		driver.quit();
	}

}
