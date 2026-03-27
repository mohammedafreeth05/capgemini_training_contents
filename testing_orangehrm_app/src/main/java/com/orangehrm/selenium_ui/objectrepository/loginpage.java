package com.orangehrm.selenium_ui.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginpage {
	public loginpage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	@FindBy(name = "username")
	private WebElement username;
	
	@FindBy(name = "password")
	private WebElement password;
	
	@FindBy(css = "[type=\"submit\"]")
	private WebElement loginbtn;
	
	@FindBy(xpath = "//p[.='Forgot your password? ']")
	private WebElement forgotpass;
	
	@FindBy(css = "a[href='https://www.linkedin.com/company/orangehrm/mycompany/']")
	private WebElement linkedinlink;
	
	@FindBy(css = "a[href='https://www.facebook.com/OrangeHRM/']")
	private WebElement facebooklink;
	
	@FindBy(css = "a[href='https://twitter.com/orangehrm?lang=en']")
	private WebElement twitterlink;
	
	@FindBy(css = "a[href='https://www.youtube.com/c/OrangeHRMInc']")
	private WebElement youtubelink;
	
	@FindBy(partialLinkText = "OrangeHRM, Inc")
	private WebElement orangehrm;

	public WebElement getUsername() {
		return username;
	}

	public void setUsername(String un) {
		getUsername().sendKeys(un);
	}

	public WebElement getPassword() {
		return password;
	}

	public void setPassword(String pwd) {
		getPassword().sendKeys(pwd);
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}

	public void clickLoginbtn() {
		getLoginbtn().click();
	}

	public WebElement getForgotpass() {
		return forgotpass;
	}

	public void clickForgotpass() {
		getForgotpass().click();
	}

	public WebElement getLinkedinlink() {
		return linkedinlink;
	}

	public void clickLinkedinlink() {
		getLinkedinlink().click();
	}

	public WebElement getFacebooklink() {
		return facebooklink;
	}

	public void clickFacebooklink() {
		getFacebooklink().click();
	}

	public WebElement getTwitterlink() {
		return twitterlink;
	}

	public void clickTwitterlink() {
		getTwitterlink().click();
	}

	public WebElement getYoutubelink() {
		return youtubelink;
	}

	public void clickYoutubelink() {
		getYoutubelink().click();
	}

	public WebElement getOrangehrm() {
		return orangehrm;
	}

	public void clickOrangehrm() {
		getOrangehrm().click();
		}
	
	//business logic
	
	//login
	public void login(String validusername,String validpassword) {
		setUsername(validusername);
		setPassword(validpassword);
		clickLoginbtn();
		
	}
}
