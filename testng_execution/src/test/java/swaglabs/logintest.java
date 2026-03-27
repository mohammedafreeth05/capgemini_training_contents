package swaglabs;


import org.testng.annotations.Test;

import ObjectRepository.baseclass;
import ObjectRepository.loginpage;

public class logintest extends baseclass{
	
	@Test
	public void login() {
		
		//assigning driver to loginpage
		loginpage lp=new loginpage(driver);
		
		//login action
		lp.enterurl();
		lp.enterdetails("standard_user","secret_sauce");
		lp.clicklogin();
		//driver.quit();
}
	
	}
