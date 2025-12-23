package browserStackAutomation;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.browserStack.Pages.CartPage;
import com.browserStack.Pages.CheckoutPage;
import com.browserStack.Pages.CommonPage;
import com.browserStack.Pages.LoginPage;
import com.browserStack.Pages.ProductOrderPage;
import com.browserStack.Utils.ConfigReader;
import com.browserStack.Utils.WebDriverFactory;

public class BaseTest {
	
	static WebDriver driver=null;
	CommonPage cpage=null;
	LoginPage loginpage=null;
	CartPage cartpage=null;
	CheckoutPage checkout=null;
	ProductOrderPage order=null;
	static ExtentReports reports=null;
	static ExtentTest test=null;
	WebDriverFactory driverFactory=null;
	
	//variables to read particular data from excel
	String Username=null;
	String Password=null;
	String vendor=null;
	String Product=null;
	String quantity=null;
	
	//private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	@BeforeClass
	public void setupTestConfiguration() {
		
		driverFactory=new WebDriverFactory();
		driver=driverFactory.launchBrowser(ConfigReader.getConfigValue("browserType"),ConfigReader.getConfigValue("applicationUrl"));
		cpage=new CommonPage(driver);
		loginpage=new LoginPage(driver);
		cartpage=new CartPage(driver);
		checkout=new CheckoutPage(driver);
		order=new ProductOrderPage(driver);
		
		//System.out.println(reports);
	}
	
//	//@BeforeSuite
//	public void setUpReportConfig() {
//		reports=ExtentReporter.setUpReportConfiguration();
//	}
//	
//	//@AfterSuite
//	public void endReport() {
//		
//		reports.flush();
//		}
	

	@AfterClass
	public void tearDown() {
		driverFactory.quitBrowser(driver);
	}

	
	
}
