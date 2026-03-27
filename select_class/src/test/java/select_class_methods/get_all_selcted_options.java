package select_class_methods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class get_all_selcted_options {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://demoqa.com/select-menu");
	Thread.sleep(2000);
	
	WebElement listbox=driver.findElement(By.id("cars"));
	Select sel=new Select(listbox);
	
	sel.selectByVisibleText("Audi");
	sel.selectByVisibleText("Saab");
	sel.selectByVisibleText("Opel");
	Thread.sleep(2000);
	
	System.out.println(sel.getAllSelectedOptions());
	List<WebElement> options=sel.getAllSelectedOptions();
	for(WebElement opt:options) {
		System.out.println(opt.getText());
	}
	//it will give all options selected according to the order of options in html
	
	driver.quit();
}
}
