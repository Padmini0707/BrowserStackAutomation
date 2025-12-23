package com.browserStack.Utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {
	
	public static void applyImplicitWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public static void applyWaitforPresenceofElement(WebDriver driver,String element) {
		
		new WebDriverWait(driver, Duration.ofSeconds(90))
				.until(ExpectedConditions.elementToBeClickable(By.xpath(element)))
				.click();
	}
	
	public static String presenceOfWebElement(WebDriver driver,String element) {
		String value=null;
		int attempts = 0;
	    while(attempts < 5) {
	        try {
	        		value=new WebDriverWait(driver,Duration.ofSeconds(90))
	        		.until(ExpectedConditions.elementToBeClickable(By.xpath(element))).getText();
	            }
	         catch(StaleElementReferenceException e) {
	        
	        }
	        attempts++;
	         
	}
	
		return value;
				
		
	}
	
	
	public static String getTextByVisibility(WebDriver driver,WebElement element) {
		return new WebDriverWait(driver,Duration.ofSeconds(50))
        		.until(ExpectedConditions.visibilityOf(element)).getText();
	}
	

}
