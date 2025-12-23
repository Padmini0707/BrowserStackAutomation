package com.browserStack.Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	private WebDriver driver;
	
	public LoginPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="#username>div")//div[text()='Select Username']
	private WebElement username;
	
	@FindBy(css="#password>div")  //div[text()='Select Password']
	private WebElement password;
	
	@FindBy(xpath=" //div[@class=' css-1s9izoc']/child::div[2]/div")
	private List<WebElement> userLists;
	
	@FindBy(xpath="//div[text()='testingisfun99']")
	private WebElement passwordList;
	
	@FindBy(id="login-btn")
	private WebElement login;
	
	@FindBy(className="api-error")
	private WebElement error;
	
	public  void selectUsername(String option) {
		System.out.println(option);
		CommonPage.selectDynamicDropDown(username, userLists, option);
	}
	
	public void selectPassword() {
		CommonPage.clickElement(password);
		CommonPage.clickElement(passwordList);
	}
	
	public void login() {
		CommonPage.clickElement(login);
	}
	
	public void LoginToApplication(String username,String password) {
		if(username!=null && password!=null) {
			//System.out.println("User name: "+username);
			selectUsername(username);
			selectPassword();
			login();
		}
	}
	
	public String verifyErrorMessage() {
		return CommonPage.getPageText(error);
	}

}
