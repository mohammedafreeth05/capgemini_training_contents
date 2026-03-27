package select_class_methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class learning_deselect_methods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		Thread.sleep(4000);
		
		WebElement skill=driver.findElement(By.id("select-multiple-native"));
		Select sel=new Select(skill);
		
		sel.selectByVisibleText("John Hardy Women's L...");
		sel.selectByVisibleText("Mens Cotton Jacket...");
		sel.selectByVisibleText("Fjallraven - Foldsac...");
		sel.selectByVisibleText("Mens Casual Premium ...");
		Thread.sleep(2000);
		
		//deselectByIndex
		sel.deselectByIndex(0);
		Thread.sleep(3000);
		
		//deselectByValue
		sel.deselectByValue("Mens Cotton Jacket");
		Thread.sleep(2000);
		
		//deselectByVisibleText
		sel.deselectByVisibleText("John Hardy Women's L...");
		Thread.sleep(2000);
		
		//deSelectByContainsVisibleText
		sel.deSelectByContainsVisibleText("Mens Casual");
		Thread.sleep(2000);
		
		sel.selectByVisibleText("John Hardy Women's L...");
		sel.selectByVisibleText("Mens Cotton Jacket...");
		sel.selectByVisibleText("Fjallraven - Foldsac...");
		sel.selectByVisibleText("Mens Casual Premium ...");
		Thread.sleep(2000);
		
		//deselectAll
		sel.deselectAll();
		Thread.sleep(2000);
		
		driver.quit();
	}

}
