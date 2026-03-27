package file_upload_popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class file_upload_popup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/fileUpload?sublist=0");
		Thread.sleep(2000);
		
		driver.findElement(By.id("resume")).sendKeys("C:\\Users\\moham\\Downloads\\slidesgo-paw-fect-solutions-designing-a-comprehensive-pet-care-management-website-20240724030501NZ7c.pdf");
		Thread.sleep(2000);
		
		driver.quit();
	}

}
