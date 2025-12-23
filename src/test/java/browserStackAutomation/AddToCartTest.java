package browserStackAutomation;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.browserStack.Pages.CommonPage;
import com.browserStack.Utils.ConfigReader;

public class AddToCartTest extends BaseTest{
	
	@BeforeTest
	void getLoginCredential() {
		Username=(String) ConfigReader.getExcelTestData("Login").clone()[0][0];
		Password=(String) ConfigReader.getExcelTestData("Login").clone()[0][1];
	}
	
	@AfterClass
	void settearDown() {
		
		CommonPage.SiginInOut();
		//tearDown();
	}
	
	
	@DataProvider(name="addSingleItem")
	Object[][] setupSingleItemData() {
		int index=ConfigReader.findCellByValue("CartPage", ConfigReader.ConfigFileReader().get("singlevendor"));
		return ConfigReader.getCellValueBasedonRowIndex("CartPage", index);
	
		
	}
	@DataProvider(name="addMultipleItem")
	Object[][] setupMulipleItemData() {
		int index=ConfigReader.findCellByValue("CartPage", ConfigReader.ConfigFileReader().get("multivendor"));
		return ConfigReader.getCellValueBasedonRowIndex("CartPage", index);
		
	}
	
	@Test(priority=1)
	public void logIntoApplication() {
		CommonPage.SiginInOut();
		System.out.println(Username+ ": "+Password);
		loginpage.LoginToApplication(Username,Password);
	}
	
	
	@Test(priority=2,dataProvider="addSingleItem",dependsOnMethods="logIntoApplication")
	void addSingleItemToCart(String Vendors,String ProductName,String Quantity) {
		test=reports.createTest("TestCase : AddSingleProductToCart and Verify the quantity and price");
		Assert.assertEquals(CommonPage.verifySignedUser(),Username, Username +" not able to login to application ");
		test.pass("User has logged in before searching the product");
		
		int expectedquatity=Integer.parseInt(Quantity);
		cartpage.addProductToCart(Vendors, ProductName, expectedquatity);
		test.pass("Single Product added to the Cart");
		
		Assert.assertTrue(cartpage.cartVerification(ProductName, expectedquatity));
		test.pass("Product Quantity and Price displayed correctly. ");
		//test.log(Status.PASS, MarkupHelper.createLabel("PASS", ExtentColor.GREEN));
		
	}
	
	@Test(priority=3,dataProvider="addMultipleItem",dependsOnMethods="logIntoApplication")
	void addMultipleItemToCart(String Vendors,String ProductName,String Quantity) {
		test=reports.createTest("TestCase : Add Multiple ProductToCart and Verify the quantity and price");
		
		int expectedquatity=Integer.parseInt(Quantity);
		cartpage.addProductToCart(Vendors, ProductName, expectedquatity);
		test.pass("Multiple Products added to the cart");
		
		Assert.assertTrue(cartpage.cartVerification(ProductName, expectedquatity));
		test.pass("Multiple Product Quantity and Price displayed correctly. ");
		//test.log(Status.PASS, MarkupHelper.createLabel("PASS", ExtentColor.GREEN));
	}
 
	@Test(priority=4,dependsOnMethods="addSingleItemToCart",dataProvider="addSingleItem")
	void removeItemFromCart(String Vendors,String ProductName,String Quantity) {
		test=reports.createTest("Remove item from cart");
		boolean result=cartpage.removeItem(ProductName);
		Assert.assertTrue(result,"Item not removed from the cart..");
		test.pass(ProductName+" Item/Items Removed from the Cart" );
		//test.log(Status.PASS, MarkupHelper.createLabel("PASS", ExtentColor.GREEN));
	}
}
