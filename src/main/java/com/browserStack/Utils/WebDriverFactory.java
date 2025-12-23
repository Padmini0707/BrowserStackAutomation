package com.browserStack.Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class WebDriverFactory {
	
	 private WebDriver driver;
	
	
	
	public  WebDriver launchBrowser(String browser,String Url) {
		if(browser.equalsIgnoreCase("chrome")) {
			this.driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			this.driver=new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("Safari")) {
			this.driver=new SafariDriver();
		}
		
		driver.manage().deleteAllCookies();
		WaitUtils.applyImplicitWait(driver);
		driver.manage().window().maximize();
		if(driver!=null) {
			driver.get(Url);
		}
		else {
			throw new IllegalStateException("Driver not initialized. Call launchBrowser() first.");
		}
		return driver;
		
	}
	
	public  void quitBrowser(WebDriver driver) {
		if(driver!=null) {
			driver.quit();
		}
		else {
			System.out.println("Browser already terminated...");
		}
	}

}
