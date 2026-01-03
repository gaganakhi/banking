package com.banking.testCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {
	public String baseURL ="https://demo.guru99.com/V1/index.php";
	public String username ="mngr651477";
	public String password = "umepUpY";
	public static WebDriver driver;
	
	@BeforeClass
	public void setup() {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"//Drivers//chromedrive.exe");
		driver = new ChromeDriver();
	}
	
	
	@AfterClass
	public void teardown() {
		driver.quit();
	}
	
}
