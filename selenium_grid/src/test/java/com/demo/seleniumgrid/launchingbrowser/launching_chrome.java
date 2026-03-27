package com.demo.seleniumgrid.launchingbrowser;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class launching_chrome {
public static void main(String[] args) throws MalformedURLException, InterruptedException {
	ChromeOptions options=new ChromeOptions();
	WebDriver driver=new RemoteWebDriver(new URL(" http://localhost:4444"), options);
	//navigating to an application
	driver.get("https://www.selenium.dev/downloads/");
	Thread.sleep(3000);
	driver.quit();
	
	
}
}
