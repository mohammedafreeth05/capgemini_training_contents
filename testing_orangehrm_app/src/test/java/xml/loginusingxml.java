package xml;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

public class loginusingxml {
@Test
public void login() throws SAXException, IOException, ParserConfigurationException {
	//read from xml file
	Document file = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(new File("./src/main/resources/xml/loginpage.xml"));
	//fetching the string values
	String username =file.getElementsByTagName("Usernamefield").item(0).getTextContent();
	String password =file.getElementsByTagName("Passwordfield").item(0).getTextContent();
	String loginbtn=file.getElementsByTagName("loginbtn").item(0).getTextContent();
	
	//splitting locator and value
	String userloc= username.split(":")[0];
	String userval= username.split(":")[1];
	
	String passloc= password.split(":")[0];
	String passval= password.split(":")[1];
	
	String btnloc= loginbtn.split(":")[0];
	String btnval= loginbtn.split(":")[1];
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	if(userloc.equals("name"))
		driver.findElement(By.name(userval)).sendKeys("Admin");
	if(passloc.equals("name"))
		driver.findElement(By.name(passval)).sendKeys("admin123");
	if(btnloc.equals("cssSelector"))
		driver.findElement(By.cssSelector(btnval)).click();
	
	driver.quit();
	

}
}
