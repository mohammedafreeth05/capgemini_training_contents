package task;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class login {
	WebDriver driver;
@Test
public void login() throws IOException {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	FileInputStream fi=new FileInputStream("./src/main/java/orangehrm_common_data/task.properties");
	Properties prop=new Properties();
	prop.load(fi);
	
	String url=prop.getProperty("url");
	String un=prop.getProperty("username");
	String pass=prop.getProperty("password");
	
	
	

}
}
