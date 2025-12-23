package com.browserStack.Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.browserStack.Utils.WaitUtils;

public class CartPage {
	
	private WebDriver driver;
	
	public CartPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//dynamic elements are handled in cart page
	//vendor
	private String vendor="//span[text()='";
	private String closer="']";
	
	//checkout
	
	@FindBy(css=".buy-btn")
	private WebElement checkOut;
	
	@FindBy(css=".bag__quantity")
	private WebElement bag_quantity; 
	
	@FindBy(xpath="//span[contains(@class,'float-cart')]")
	private WebElement openCart;
	
	//product add to cart
	private String addToCartXpath1="//p[text()='";
	private String addToCartXpath2="']/following-sibling::div[@class='shelf-item__buy-btn']";
	
	//closeCartPage
	private String closeCartXpath="//div[contains(@class,'close-btn')]";
	
	
	//Creating Actions class to move to particular element in webpage
	
	private String quantityofEachProduct="//div[@class='float-cart__shelf-container']/descendant::p[text()='";
	
	
	private String proceodProduct1="//p[text()='";
	private String proceodProduct2="']/following-sibling::div/child::div[@class='val']";
	
	
	private String actualProductPrice1="//p[text()='";
	private String actualProductPrice2="']/parent::div/following-sibling::div/p";
	
	
	
	public void closeCartPage(WebDriver driver) {
		
	//.float-cart__header
//		Actions act=new Actions(driver);
//		act.moveToElement(driver.findElement(By.xpath(closeCartXpath))).click().build().perform();
		//WaitUtils.applyWaitforPresenceofElement(driver,closeCartXpath);
		//WaitUtils.ElementInteractableWait(driver,"//div[contains(@class,'close-btn')]");
		
		((JavascriptExecutor)driver).executeScript("arguments[0].click()",
		driver.findElement(By.xpath("//div[contains(@class,'close-btn')]")));
	}
	
	public void addProductToCart(String expectedVendor,String expectedProduct,int quantity) {
		//click on vendor element
		Actions act=new Actions(driver);
		int count=0;
		while (count<quantity) {
		WebElement selectVendor=driver.findElement(By.xpath(vendor+expectedVendor+closer));
		CommonPage.clickElement(selectVendor);
		String completeaddToCartXpath=addToCartXpath1+expectedProduct+addToCartXpath2;
		WaitUtils.applyWaitforPresenceofElement(driver, completeaddToCartXpath);//add to cart
		closeCartPage(driver); //close the cart button
		act.moveToElement(selectVendor).build().perform();
		CommonPage.clickElement(selectVendor);
		
		count++;
		}
		
	}
	
	public void checkOutFlowWithoutProduct() {
		CommonPage.clickElement(openCart);
			checkOut.click();
	}
	
	public boolean cartVerification(String product,int quantity) {
		CommonPage.clickElement(openCart);
		String eachQuantity =WaitUtils.presenceOfWebElement(driver, quantityofEachProduct+quantity+closer);
		//String eachQuantity=CommonPage.getPageText(driver.findElement(By.xpath(quantityofEachProduct+quantity+closer)));
		
		System.out.println(eachQuantity);
		int eachqaunt=Integer.parseInt(eachQuantity.substring(eachQuantity.length()-1));
		
		
		String eachProductPrice=CommonPage.removeStringSpace(
				CommonPage.getPageText(driver.findElement(By.xpath(proceodProduct1+product+proceodProduct2))));
		String actaualProductPrice=CommonPage.removeStringSpace(
				CommonPage.getPageText(driver.findElement(By.xpath(actualProductPrice1+quantity+actualProductPrice2))));
		closeCartPage(driver);
		if(quantity==eachqaunt && eachProductPrice.equals(actaualProductPrice)) {

			return true;
		}
		
		return false;
	}
	
	
	public void clickOnCheckOut() {
		//open the cart
		new WebDriverWait(driver, Duration.ofSeconds(10))
		.until(ExpectedConditions.elementToBeClickable(openCart)).click();
		//CommonPage.clickElement(openCart);
		System.out.println(WaitUtils.getTextByVisibility(driver, bag_quantity));
		if(Integer.parseInt(WaitUtils.getTextByVisibility(driver, bag_quantity))>0) {
			CommonPage.clickElement(checkOut);
		}
		else {
			CommonPage.clickElement(checkOut);
		}
		
	}
	
	public boolean removeItem(String product) {
		CommonPage.clickElement(openCart);
		((JavascriptExecutor)driver).executeScript("arguments[0].click()",
				driver.findElement(By.xpath("//div[@class='float-cart__content']/descendant::p[text()='"+product+"']/parent::div/preceding-sibling::div[@class='shelf-item__del']"))
				);
		return true;
		
	}
	
	
}
