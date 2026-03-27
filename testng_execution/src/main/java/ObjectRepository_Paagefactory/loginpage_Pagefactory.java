package ObjectRepository_Paagefactory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginpage_Pagefactory {
	public WebDriver driver;
	
	public loginpage_Pagefactory(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id = "user-name")
	WebElement username;
	
	@FindBy(id = "password")
	WebElement password;
	
	@FindBy(id = "login-button")
	WebElement loginbtn;
	
	//business logic (login action)
		public void enterurl(String url) {

			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			
			driver.get(url);
		}
		
		public void enterdetails(String un,String pass) {
			username.sendKeys(un);
			password.sendKeys(pass);
		}
		
		public void clicklogin() {
			loginbtn.click();
		}

	
	
}
