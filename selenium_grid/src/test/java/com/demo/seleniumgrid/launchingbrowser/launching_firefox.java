package com.demo.seleniumgrid.launchingbrowser;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class launching_firefox {
	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		
	
	FirefoxOptions options=new FirefoxOptions();
	WebDriver driver=new RemoteWebDriver(new URL(" http://localhost:4444"), options);
	//navigating to an application
	driver.get("https://www.selenium.dev/downloads/");
	Thread.sleep(3000);
	driver.quit();
}
}