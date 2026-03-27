package generic_utility;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class demo_baseclass {

	
	@BeforeSuite
	public void beforesuite() {
		System.out.println("Executing beforesuite");
	}
	@BeforeTest
	public void beforetest() {
		System.out.println("Executing beforetest");
	}
	@BeforeClass
	public void beforeclass() {
		System.out.println("Executing beforeclass");
	}
	@BeforeMethod
	public void beforemethod() {
		System.out.println("Executing beforemethod");
	}
	
	@AfterSuite
	public void aftersuite() {
		System.out.println("Executing aftersuite");
	}
	@AfterTest
	public void aftertest() {
		System.out.println("Executing aftertest");
	}
	@AfterClass
	public void afterclass() {
		System.out.println("Executing afterclass");
	}
	@AfterMethod
	public void aftermethod() {
		System.out.println("Executing aftermethod");
	}
	
}
