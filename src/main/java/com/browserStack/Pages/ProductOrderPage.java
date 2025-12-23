package com.browserStack.Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.browserStack.Utils.WaitUtils;

public class ProductOrderPage {

	private WebDriver driver;
	public ProductOrderPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="orders")
	private WebElement orders;
	
	@FindBy(xpath="//span[text()='Total']/parent::div/following-sibling::div/span")
	private WebElement totalAmount;
	
	@FindBy(xpath="//strong[text()='Title:']/parent::div")
	private List<WebElement> orderTitle;
	
	
	
	public void gotoOrders() {
		CommonPage.clickElement(orders);
	}
	
	//get the matching price from the product list
	
	public boolean matchedProductName(String value) {
		boolean flag=false;
		for(WebElement ele:orderTitle) {
			String actualValue=WaitUtils.getTextByVisibility(driver, ele);
			if(actualValue.contains(value)) {
				flag=true;
				break;
			}
		}
		return flag;
	}
	
	
	public boolean matchedProductAmount(String value) {
		boolean flag=false;
			String actualValue=WaitUtils.getTextByVisibility(driver, totalAmount);
			if(value.contains(actualValue)) {
				flag=true;
			}
		return flag;
	}
}
