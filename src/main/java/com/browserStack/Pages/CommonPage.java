package com.browserStack.Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CommonPage {
	
	private static WebDriver driver;
	
	public CommonPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="signin")
	private static WebElement signinElement;
	
	
	@FindBy(className="username")
	private static WebElement signedUser;
	
	
	public  static String verifyURL() {
		return driver.getCurrentUrl();
	}
	
	public static String verifyPageTitle() {
		return driver.getTitle();
	}
	
	public static  void clickElement(WebElement element) {
		element.click();
	}
	
	public static void SiginInOut() {
		clickElement(signinElement);
	}
	
	public static String getPageText(WebElement element) {
		return element.getText();
	}
	
	public static String verifySignedUser() {
		return getPageText(signedUser);
	}
	
	public static String removeStringSpace(String str) {
		return str.replace(" ", "");
	}
	
	
	public static void enterData(WebElement element,String value) {
		element.sendKeys(value);	
		
	}
	public static void selectDynamicDropDown(WebElement element,List<WebElement> elements,String option) {
		clickElement(element);
		for(WebElement ele:elements) {
			System.out.println("Select option : "+ele.getText());
			if(ele.getText().equals(option)) {
				//System.out.println("Selected option : "+ele.getText());
				ele.click();
				break;
			}
		}
	}
}
