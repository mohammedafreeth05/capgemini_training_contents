package select_class_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class learning_select_class_methods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(4000);
		
		WebElement skill=driver.findElement(By.id("Skills"));
		Select sel=new Select(skill);
		//selectByIndex
		sel.selectByIndex(9);//index starts from 0
		Thread.sleep(2000);
		
		//selectByValue
		sel.selectByValue("Backup Management");
		Thread.sleep(2000);
		
		//selectByVisibleText
		sel.selectByVisibleText("Client Server");
		Thread.sleep(2000);
		
		//selectByContainsVisibleText
		sel.selectByContainsVisibleText("Aut");//it selects option which contains "Aut"
		Thread.sleep(2000);
		
		
				
		driver.quit();
	}

}
