package navigation_api_methods;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class task {
	public static void main(String[] args) throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		//navigate to google
		driver.get("https://www.google.co.in/index.html");
		Thread.sleep(2000);
		
		driver.findElement(By.id("APjFqb")).sendKeys("automation");
		Thread.sleep(2000);
		
		
		driver.navigate().to("https://www.amazon.in/?tag=msndeskabkin-21&ref=pd_sl_8m0512m97v_e&adgrpid=1317216540160148&hvadid=82326299627209&hvnetw=o&hvqmt=e&hvbmt=be&hvdev=c&hvlocint=&hvlocphy=149966&hvtargid=kwd-82326918609608:loc-90&hydadcr=5623_2377284&mcid=f13fcffd1964377ea436bb8da9e6f147&msclkid=7dcd0a1a0e401301d38a63bf036fd0d3");
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("tools");
		Thread.sleep(2000);
		
		
		driver.navigate().refresh();
		Thread.sleep(2000);
		
		
		driver.navigate().back();
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		
		driver.quit();
}
}