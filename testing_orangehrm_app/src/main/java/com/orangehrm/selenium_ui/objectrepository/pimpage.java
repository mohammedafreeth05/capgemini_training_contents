package com.orangehrm.selenium_ui.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pimpage {
	public pimpage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "//button[.=' Add ']")
	private WebElement addempbtn;
	
	@FindBy(xpath = "//span[.='Configuration ']/i")
	private WebElement configdropdown;
	
	@FindBy(partialLinkText = "Termination Reasons")
	private WebElement terminationlink;

	public WebElement getTerminationlink() {
		return terminationlink;
	}

	public void clickTerminationlink() {
		getTerminationlink().click();
	}

	public WebElement getConfigdropdown() {
		return configdropdown;
	}

	public void clickConfigdropdown() {
		getConfigdropdown().click();
	}

	public WebElement getAddempbtn() {
		return addempbtn;
	}

	public void clickAddempbtn() {
		getAddempbtn().click();
	}
	
}
