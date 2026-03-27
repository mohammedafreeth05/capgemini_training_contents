package properties_login;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class login_using_propertiesOR {
	WebDriver driver;
@Test
public void login() throws IOException {
	FileInputStream  fis=new FileInputStream("./src/main/java/object_repo_properties/login.properties");
	Properties prop=new Properties();
	prop.load(fis);
	driver=new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.findElement(By.name(prop.getProperty("un").split(":")[1])).sendKeys("Admin");
	driver.findElement(By.name(prop.getProperty("pass").split(":")[1])).sendKeys("admin123");
	driver.findElement(By.cssSelector(prop.getProperty("loginbtn").split(":")[1])).click();
	driver.quit();
}
}
