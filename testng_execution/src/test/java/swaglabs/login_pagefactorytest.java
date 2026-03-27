package swaglabs;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import ObjectRepository_Paagefactory.loginpage_Pagefactory;

public class login_pagefactorytest{
	WebDriver driver;
	@Test
	public void login() {
		ChromeOptions copt=new ChromeOptions();
		copt.addArguments("--incognito");
		driver=new ChromeDriver(copt);
		//assigning driver to loginpage
		loginpage_Pagefactory lp=new loginpage_Pagefactory(driver);
		
		//login action
		lp.enterurl("https://www.saucedemo.com/");
		lp.enterdetails("standard_user","secret_sauce");
		lp.clicklogin();
		//driver.quit();
}
}
