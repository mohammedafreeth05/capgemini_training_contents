package relative_locators;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class relativeloc_assign2 {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demoapps.qspiders.com/ui?scenario=1");
	Thread.sleep(2000);
	WebElement namebar=driver.findElement(By.id("name"));
	namebar.sendKeys("Naveen Kumar K");
	WebElement emailbar=driver.findElement(RelativeLocator.with(By.tagName("input")).below(namebar));
	emailbar.sendKeys("naveen@gmail.com");
	WebElement passwordbar=driver.findElement(RelativeLocator.with(By.tagName("input")).below(emailbar));
	passwordbar.sendKeys("1234567");
	driver.findElement(RelativeLocator.with(By.tagName("button")).below(passwordbar)).click();
;}
}
