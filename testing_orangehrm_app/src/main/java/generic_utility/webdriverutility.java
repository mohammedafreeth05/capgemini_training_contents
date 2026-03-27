package generic_utility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class webdriverutility {
	WebDriver driver;
	WebDriverWait wait;
	public webdriverutility(WebDriver driver){
		this.driver=driver;
	}
	//manage
	public void configmaximizedbrowser() {
		driver.manage().window().maximize();
	}
	public void configminimizedbrowser() {
		driver.manage().window().minimize();
	}
	public void configfullscreenbrowser() {
		driver.manage().window().fullscreen();
	}
	public Dimension fetchbrowsersize() {
		Dimension dimension=driver.manage().window().getSize();
		return dimension;
	}
	public void configbrowsersize(int width,int height) {
		driver.manage().window().setSize(new Dimension(width, height));
	}
	public Point  fetchbrowserposition() {
		Point point=driver.manage().window().getPosition();
		return point;
	}
	public void configbrowserposition(int x,int y) {
		driver.manage().window().setPosition(new Point(x, y));
	}
	
	//navigate
	//navigateto
	public void navigateToApplication(String url) {
		driver.navigate().to(url);
	}
	//forward
	public void navigateForward() {
		driver.navigate().forward();
	}
	public void navigateBackward() {
		driver.navigate().back();
	}
	public void refreshPage() {
		driver.navigate().refresh();
	}
	
	//get
	public void enterUrl(String url) {
		driver.get(url);
	}
	//get title
	public String fetchApplicationTitle() {
		String title=driver.getTitle();
		return title;
	}
	//get current url
	public String fetchCurrentApplicationUrl() {
		String  currenturl=driver.getCurrentUrl();
		return currenturl;
	}
	//close
	public void closingBrowserTab() {
		driver.close();
	}
	//quit
	public void closingBrowserWindow() {
		driver.quit();
	}
	
	//timeouts
	//implicit wait
	public void handlingImplicitTimeout(long timeInSeconds) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeInSeconds));
	}
	//expicit wait
	public void waitTillElementIsClickable(WebElement element,long maximumTimeToWait) {
		wait=new WebDriverWait(driver,Duration.ofSeconds(maximumTimeToWait));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public void waitTillTheElementIsVisible(WebElement element,long maxTimeToWait) {
		wait=new WebDriverWait(driver,Duration.ofSeconds(maxTimeToWait));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	
	//popups
	public void clickOnAccept() {
		driver.switchTo().alert().accept();
	}
	public void clickOnDismiss() {
		driver.switchTo().alert().dismiss();
	}
	public void typeMessageInPopup(String text) {
		driver.switchTo().alert().sendKeys(text);
	}
	public String printPopupMessage() {
		String msg=driver.switchTo().alert().getText();
		return msg;
	}
	
	//child window switching
	public void switchingToChildWindow() {
		String parentid=driver.getWindowHandle();
		Set<String> allids=driver.getWindowHandles();
		allids.remove(parentid);
		for(String childid:allids) {
			driver.navigate().to(childid);
		}
	}
	
	//iframes
		public void switchFrameIndex(int index) {
			driver.switchTo().frame(index);
		}
		public void switchFrameByIndexOrname(String idOrNumValue) {
			driver.switchTo().frame(idOrNumValue);
		}
		public void switchFrameByFrameElement(WebElement frameElement) {
			driver.switchTo().frame(frameElement);
		}
		public void switchBacktheControltoPreviousPage() {
			driver.switchTo().parentFrame();
		}
		public void switchBacktheControltoMainPage() {
			driver.switchTo().defaultContent();
		}
	
}
