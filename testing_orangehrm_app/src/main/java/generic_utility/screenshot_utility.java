package generic_utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class screenshot_utility {
//	public screenshot_utility(WebDriver driver) {
//		this.driver=driver;
//	}
	//capture a page
	public String captureScreenshot(WebDriver driver,String testname ) throws IOException {
		//create a method for timestamp
			String timestamp=new SimpleDateFormat("[yyyy-mm-dd][hh-mm-ss]") .format(new Date());
			String path="./test_reports/"+testname+timestamp+".png";
			
			TakesScreenshot ts=(TakesScreenshot)driver;
			File temp=ts.getScreenshotAs(OutputType.FILE); 
			try {
			File perm=new File(path);
			FileHandler.copy(temp, perm);
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			return path;
	}
	//capture a web element
	public String captureScreenshot(WebElement element,String testname ) throws IOException {
		//create a method for timestamp
			String timestamp=new SimpleDateFormat("[yyyy-mm-dd][hh-mm-ss]") .format(new Date());
			String path="./test_reports/"+testname+timestamp+".png";
			
			File temp=element.getScreenshotAs(OutputType.FILE); 
			try {
			File perm=new File(path);
			FileHandler.copy(temp, perm);
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			return path;
	}
}
