package com.orangehrm.selenium_ui.objectrepository_test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import com.orangehrm.selenium_ui.objectrepository.addemployeepage;
import com.orangehrm.selenium_ui.objectrepository.dashboardpage;
import com.orangehrm.selenium_ui.objectrepository.loginpage;
import com.orangehrm.selenium_ui.objectrepository.pimpage;

public class addemployeetest {
	WebDriver driver;
	 @Test
	 public void addemp() {
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 loginpage lp=new loginpage(driver);
		 dashboardpage dp=new dashboardpage(driver);
		 pimpage pp=new pimpage(driver);
		 addemployeepage ap=new addemployeepage(driver);
		 
		 lp.login("Admin","admin123");
		 dp.clickPimlink();
		 pp.clickAddempbtn();
		 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		 wait.until(ExpectedConditions.elementToBeClickable(ap.getLoginToggle()));
		 ap.addEmployeedetails("Naveen", "Kumar","K", "001");
		 
		 wait.until(ExpectedConditions.visibilityOf(ap.getUserName()));
		 ap.addempcredentials("naveen123", "naveen@123");
	 }
}
