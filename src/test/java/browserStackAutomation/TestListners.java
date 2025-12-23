package browserStackAutomation;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.browserStack.Utils.ConfigReader;
import com.browserStack.Utils.ExtentReporter;

public class TestListners extends BaseTest implements ITestListener{
	
	



	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		reports=ExtentReporter.setUpReportConfiguration();
	}

	
	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("On Test Success");
		test.log(Status.PASS, MarkupHelper.createLabel(result.getName() + " : PASS", ExtentColor.GREEN));
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("On Test Failure");
		//code to add screenshot for failed testcase
		test=reports.createTest(result.getName() +"TestCase Failed");
		String captureScreenShotPath=null;
		captureScreenShotPath=ExtentReporter.TakeScreenShots(result.getName(), driver);
		test.addScreenCaptureFromPath(captureScreenShotPath);
		test.fail(result.getName() +" Testcase failed");
		test.fail(" Reason for failure : " +result.getThrowable());
		test.log(Status.FAIL, MarkupHelper.createLabel(result.getName()+ " : FAIL" , ExtentColor.RED));
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("On Test Skipped");
		test.skip(result.getName() + "Testcase - skipped");
		test.skip("Skip reason " +result.getThrowable());
		test.log(Status.SKIP, MarkupHelper.createLabel(result.getName()+ " : SKIP" , ExtentColor.ORANGE));
	}
	
	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		System.out.println("On Test Finish");
		test.assignAuthor("Padmini");
		test.assignDevice(ConfigReader.getConfigValue("browserType"));
		reports.flush();
	}
	
}
