package screenshot;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.orangehrm.selenium_ui.objectrepository.dashboardpage;
import com.orangehrm.selenium_ui.objectrepository.loginpage;

import generic_utility.screenshot_utility;
import generic_utility.webdriverutility;

public class screenshot_using_utility  {
	public WebDriver driver;
	@Test(invocationCount = 2)
	public void screenshot() throws IOException, InterruptedException {
		driver=new ChromeDriver();
		webdriverutility wdu=new webdriverutility(driver);
		loginpage lp=new loginpage(driver);
		dashboardpage dp=new dashboardpage(driver);
		screenshot_utility su=new screenshot_utility();		
		wdu.configmaximizedbrowser();
		wdu.handlingImplicitTimeout(20);
		wdu.enterUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		lp.login("Admin", "admin123");
		Thread.sleep(8000);
		
		//capture screenshot of home page using method
		String path=su.captureScreenshot(driver, "dashboard");
		System.out.println(path);
		
		//capture screenshot of web element using method
		WebElement recruitmentLink=dp.getRecruitmentlink();
		String path1=su.captureScreenshot(recruitmentLink, "recruitment");
		System.out.println(path1);
	}
	
}
