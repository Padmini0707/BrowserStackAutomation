package com.browserStack.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.browserStack.Utils.WaitUtils;

public class CheckoutPage {
	
	private WebDriver driver;
	
	public CheckoutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="firstNameInput")
	private WebElement firstName;
	
	@FindBy(id="lastNameInput")
	private WebElement lastName;
	
	@FindBy(id="addressLine1Input")
	private WebElement address;
	
	@FindBy(id="provinceInput")
	private WebElement stateName;
	
	@FindBy(id="postCodeInput")
	private WebElement postalCode;
	
	@FindBy(id="checkout-shipping-continue")
	private WebElement submit;
	
	@FindBy(xpath="//span[contains(text(),'$')]")
	private WebElement totalPrice;
	
	@FindBy(id="confirmation-message")
	private WebElement confirmationMeaage;
	
	@FindBy(id="downloadpdf")
	private WebElement downloadRecirpt;
	
	@FindBy(tagName="//strong")
	private WebElement orderNo;
	
	@FindBy(linkText="StackDemo")
	private WebElement pageTitle;
	
	public void placeOrder(String firstname,String lastname,String addressDetail,String state,String postalcode) {
		CommonPage.enterData(firstName,firstname);
		CommonPage.enterData(lastName,lastname);
		CommonPage.enterData(address,addressDetail);
		CommonPage.enterData(stateName,state);
		CommonPage.enterData(postalCode,postalcode);
		CommonPage.clickElement(submit);
	}
	
	
	public String TotalPrice() {
		return WaitUtils.getTextByVisibility(driver, totalPrice);
	}
	
	public String confirmationCheck() {
		CommonPage.clickElement(confirmationMeaage);
		return CommonPage.getPageText(confirmationMeaage);
		
	}
	
	public String getCheckoutPageTitle() {
		return CommonPage.getPageText(pageTitle);
	}



	
	
	

}
