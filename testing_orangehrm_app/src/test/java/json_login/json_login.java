package json_login;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import 	com.orangehrm.selenium_ui.objectrepository.loginpage;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class json_login {
@Test
public void login() throws IOException {
	
	String data=new String(Files.readAllBytes(Paths.get("./src/main/java/json_object_repo/json.properties")));
	JSONObject obj=new JSONObject(data);
	JSONObject loginpage=obj.getJSONObject("login");
	
	String usertf=loginpage.getString("un"); 
	String passwordtf= loginpage.getString("pass");
	String loginbutton=loginpage.getString("loginbtn");
	
	String [] userloc=usertf.split(":");
	String [] passloc=passwordtf.split(":");
	String [] btnloc=loginbutton.split(":");
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
	//loginpage lp=new loginpage(driver);
	
	if(userloc[0].equals("name"))
		driver.findElement(By.name(userloc[1])).sendKeys("Admin");
	if(passloc[0].equals("name"))
		driver.findElement(By.name(passloc[1])).sendKeys("admin123");
	if(btnloc[0].equals("cssSelector"))
		driver.findElement(By.cssSelector(btnloc[1])).click();
	
	driver.quit();
}
}
