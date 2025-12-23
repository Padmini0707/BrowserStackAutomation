package browserStackAutomation;


import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.browserStack.Pages.CommonPage;
import com.browserStack.Utils.ConfigReader;

public class CheckoutTest extends BaseTest {
	

	@BeforeTest
	void getLoginCredential() {
		Username=(String) ConfigReader.getExcelTestData("Login").clone()[0][0];
		Password=(String) ConfigReader.getExcelTestData("Login").clone()[0][1];
		int index=ConfigReader.findCellByValue("CartPage", ConfigReader.ConfigFileReader().get("multivendor"));
		vendor= (String) ConfigReader.getCellValueBasedonRowIndex("CartPage", index).clone()[0][0];
		Product= (String) ConfigReader.getCellValueBasedonRowIndex("CartPage", index).clone()[0][1];
		quantity= (String) ConfigReader.getCellValueBasedonRowIndex("CartPage", index).clone()[0][2];
	}
	
	@BeforeMethod
	void setUpCheckoutConfig() {
		CommonPage.SiginInOut();
		loginpage.LoginToApplication(Username,Password);
	}

	@AfterMethod
	void quitCheckout() {
		CommonPage.SiginInOut();
	//	tearDown();
	}
	
	@DataProvider(name="checkout")
	Object[][] getShipmentData(){
		return ConfigReader.getExcelTestData("OrderDetails");
	
	}
	
	
	@Test(priority=1,dataProvider="checkout")
	void testPlaceOrder(String firstName,String lastName,String address,String state,String postal) {
		test=reports.createTest("Testcase : Place order with valid details");
		int expectedquatity=Integer.parseInt(quantity);
		cartpage.addProductToCart(vendor, Product, expectedquatity);
		test.pass("User added the product to cart");
		
		if(cartpage.cartVerification(Product, expectedquatity)) {
			test.pass("Cart has the selected product");
			cartpage.clickOnCheckOut();
			Assert.assertEquals(checkout.getCheckoutPageTitle(), ConfigReader.ConfigFileReader().get("checkoutpageTitle"),
					"Checkout Page Title didnot Matched");
			test.pass("User landed in : "+checkout.getCheckoutPageTitle());
			String expectedTotalPrice=checkout.TotalPrice();
			checkout.placeOrder(firstName, lastName, address, state, postal);
			Assert.assertEquals(checkout.confirmationCheck(), "Your Order has been successfully placed.","Order Confirmation Failed");
			test.pass("Order Placed Successfully");
			//test.log(Status.PASS, MarkupHelper.createLabel("PASS", ExtentColor.GREEN));
			driver.navigate().back();
			order.gotoOrders();
			
			test.pass("Navigated to Order Page");
			Assert.assertTrue(order.matchedProductName(Product),"Expected Product Not Found In Order Page");
			Assert.assertTrue(order.matchedProductAmount(expectedTotalPrice),"Total Price Found Incorrect In Order Page");
			test.pass("Product and its Total Price Matched");
			//test.log(Status.PASS, MarkupHelper.createLabel("PASS", ExtentColor.GREEN));
		}
		
	} 
	
	@Test(priority=2)
	void testCheckoutWithoutItems() {
		test=reports.createTest("Testcase: Checkout flow without adding items");
		cartpage.checkOutFlowWithoutProduct();
		test.pass("User clicked on checkout option ");
		Assert.assertEquals(CommonPage.verifyPageTitle(), "StackDemo","User able to continue shopping without item its a bug");
		test.pass("User landed on Search Page ");
		//test.log(Status.PASS, MarkupHelper.createLabel("PASS", ExtentColor.GREEN));
	}
	
	
}
