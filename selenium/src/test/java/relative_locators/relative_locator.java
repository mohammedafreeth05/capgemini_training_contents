package relative_locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class relative_locator {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demowebshop.tricentis.com/");
	Thread.sleep(2000);
	WebElement searchbar=driver.findElement(By.id("small-searchterms"));
	searchbar.sendKeys("computer");
	Thread.sleep(2000);
//	driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(searchbar)).click();
	WebElement searchbtn=driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(searchbar));
	driver.findElement(RelativeLocator.with(By.tagName("a")).above(searchbtn)).click();
}
}
