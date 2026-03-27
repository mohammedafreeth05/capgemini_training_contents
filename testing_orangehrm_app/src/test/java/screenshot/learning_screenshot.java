package screenshot;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import com.orangehrm.selenium_ui.objectrepository.dashboardpage;
import com.orangehrm.selenium_ui.objectrepository.loginpage;

import generic_utility.webdriverutility;

public class learning_screenshot {
	public WebDriver driver;
	@Test(invocationCount = 2)
	public void screenshot() throws IOException, InterruptedException {
		driver=new ChromeDriver();
		webdriverutility wdu=new webdriverutility(driver);
		loginpage lp=new loginpage(driver);
		dashboardpage dp=new dashboardpage(driver);
		
		//create a method for timestamp
		String timestamp=new SimpleDateFormat("yyyy-mm-dd[hh-mm-ss]") .format(new Date());
		
		wdu.configmaximizedbrowser();
		wdu.handlingImplicitTimeout(20);
		wdu.enterUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		lp.login("Admin", "admin123");
		Thread.sleep(8000);
		//capture screenshot of home page
		TakesScreenshot ts=(TakesScreenshot)driver;
		File temp=ts.getScreenshotAs(OutputType.FILE); 
		File perm=new File("./reports/dashboard"+timestamp+".png");
		FileHandler.copy(temp, perm);
		
		//capture screenshot of web element
		WebElement recruitmentLink=dp.getRecruitmentlink();
		File tempweb=recruitmentLink.getScreenshotAs(OutputType.FILE);
		File permweb=new File("./reports/recruitmentlink"+timestamp+".png");
		FileHandler.copy(tempweb, permweb);
	}
}
