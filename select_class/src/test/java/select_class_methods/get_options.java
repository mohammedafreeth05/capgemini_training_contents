package select_class_methods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class get_options {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Register.html");
		Thread.sleep(4000);
		
		WebElement skill=driver.findElement(By.id("Skills"));
		Select sel=new Select(skill);
		
		System.out.println(sel.getOptions());
		List<WebElement> options=sel.getOptions();
		for(WebElement opt:options) {
			System.out.println(opt.getText());
		}
		
		
		
		driver.quit();
	}

}
