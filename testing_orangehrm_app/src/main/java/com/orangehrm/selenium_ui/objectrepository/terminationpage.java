package com.orangehrm.selenium_ui.objectrepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class terminationpage {
	public terminationpage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
@FindBy(xpath = "//button[.=' Add ']")
private WebElement addbtn;

@FindBy(xpath = "//label[.='Name']/../../div/input")
private WebElement reasonfield;

@FindBy(css = "button[type='submit']")
private WebElement savebtn;

@FindBy(xpath = "//div[@role='row']//div[2]")
private List<WebElement> reasonList;

public WebElement getAddbtn() {
	return addbtn;
}

public void clickAddbtn() {
	getAddbtn().click();
}

public WebElement getReasonfield() {
	return reasonfield;
}

public void setReasonfield(String reason) {
	getReasonfield().sendKeys(reason);
}

public WebElement getSavebtn() {
	return savebtn;
}

public void clickSavebtn() {
	getSavebtn().click();
}
public void terminate(String reasons) {
	clickAddbtn();
	setReasonfield(reasons);
	clickSavebtn();
}
public List<WebElement> getReasonList() {
	return reasonList;
}

public boolean verifyTerminationReason(String expectedReason) throws InterruptedException {

	Thread.sleep(4000);

	for (WebElement ele : getReasonList()) {
		if (ele.getText().contains(expectedReason)) {
			return true;
		}
	}
	return false;
}

	
}

