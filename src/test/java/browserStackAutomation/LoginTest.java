package browserStackAutomation;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.browserStack.Pages.CommonPage;
import com.browserStack.Utils.ConfigReader;

public class LoginTest extends BaseTest{
	
	
	
	//@AfterClass
	void settearDown() {
		tearDown();
	}
	
	@DataProvider(name="loginTest")
	Object[][] loadLoginTestData() {
		return ConfigReader.getExcelTestData("Login");
	}
	

	
	@Test(dataProvider="loginTest")
	void loginValidationForBrowserStack(String username,String password) {
		test=reports.createTest("Login TestCase With Valid UserName : "+username+" and Password : "+password);
		if(username!=null && password!=null) {
			
			CommonPage.SiginInOut();
			if(!username.contains("locked_user")) {
			test.info("Logging into the Browserstack Application");
			loginpage.LoginToApplication(username,"testingisfun99");
			Assert.assertEquals(CommonPage.verifySignedUser(),username, username +"not able to login to application ");
			test.pass("Login Test case Passed and user into the - "+CommonPage.verifySignedUser() +" Page");
			CommonPage.SiginInOut();
			}
			else {
				loginpage.LoginToApplication(username,password);
				test.info("Logging into the Browserstack Application");
				Assert.assertEquals(loginpage.verifyErrorMessage(), "Your account has been locked.","Invalid User able to login to application");
				test.pass("Login Test case Passed and login error: "+loginpage.verifyErrorMessage());
				driver.navigate().refresh();
			}
		}
		else if(password==null && username!=null) {
			test.info("Logging into the Browserstack Application");
			loginpage.selectUsername(username);
			loginpage.login();
			
			Assert.assertEquals(loginpage.verifyErrorMessage(), "Invalid Password","User with invalid password able to login to application");
			driver.navigate().refresh();
		}
		
		else if(username==null && password!=null) {
			test.info("Logging into the Browserstack Application");
			loginpage.selectPassword();
			loginpage.login();
			
			Assert.assertEquals(loginpage.verifyErrorMessage(), "Invalid Username","User with invalid Username able to login to application");
			test.pass("Login Test case Passed and login error: "+loginpage.verifyErrorMessage());
			
			driver.navigate().refresh();
		}
		else {
			test.info("Logging into the Browserstack Application");
			loginpage.login();
			
			Assert.assertNotEquals(loginpage.verifyErrorMessage(), "Invalid Username","User with invalid credential able to login to application");
			test.pass("Login Test case Passed and login error: "+loginpage.verifyErrorMessage());
			driver.navigate().refresh();
		}
		
	}
	
}
