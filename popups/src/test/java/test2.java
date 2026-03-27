import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class test2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123",Keys.ENTER);
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[@class='oxd-main-menu-item']")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[class='oxd-button oxd-button--medium oxd-button--secondary']")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("i[class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']")).click();
		
		driver.findElement(By.partialLinkText("Admin")).click();
		
		driver.findElement(By.cssSelector("i[class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']")).click();
		
		driver.findElement(By.partialLinkText("ESS")).click();
		
		driver.findElement(By.cssSelector("button[class='oxd-button oxd-button--medium oxd-button--ghost']")).click();
		
		
	}

}
