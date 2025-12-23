package com.browserStack.Utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReporter {
	private static ExtentSparkReporter spark=null;
	private static ExtentReports report=null;
	private static String datetime=new SimpleDateFormat("YYYYMMDDHHMMSS").format(new Date());
	
	public static ExtentReports setUpReportConfiguration() {
		ExtentSparkReporter spark=new ExtentSparkReporter(System.getProperty("user.dir")+"\\report\\AutomationBrowserStackReport"+datetime+".html");
		report=new ExtentReports();
		report.attachReporter(spark);
		
		System.out.println(System.getProperty("user.dir")+"\\report\\AutomationBrowserStackReport"+datetime+".html");
		
		report.setSystemInfo("User", "Padmini");
		report.setSystemInfo("DateTime", datetime);
		report.setSystemInfo("System", "Windows");
		report.setSystemInfo("OS", "Window OS");
		
		//set the configuration of spark report
		spark.config().setTheme(Theme.STANDARD);
		spark.config().setReportName("Browser Stack Automation Report");
		spark.config().setDocumentTitle("Browser Stack Automation Report");
		spark.config().setTimeStampFormat(datetime);
		
		System.out.println(report);
		return report;
	}
	
	public static String TakeScreenShots(String snapName,WebDriver driver) {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		
		String dest_path=System.getProperty("user.dir")+"\\screenShots\\"+snapName+datetime+".png";
		System.out.println(dest_path);
		
		try {
			FileUtils.copyFile(source, new File(dest_path));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return dest_path;
	}

}
