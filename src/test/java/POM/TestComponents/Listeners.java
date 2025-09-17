package POM.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import POM.resources.ExtentReporterNG;

public class Listeners extends BaseTest implements ITestListener {
	
	ExtentTest test;
	ExtentReports extent = ExtentReporterNG.getReportObject();
	ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>();
	
	
	@Override
	public void onTestStart(ITestResult result) {
		 // When method is static "getReportObject" we don't need 
		                                                           // obj to call method we can call like classname.methodname
		test = extent.createTest(result.getMethod().getMethodName());
		extentTest.set(test);  // with this unique id is created for each test
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		extentTest.get().log(Status.PASS, "Test Passed");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		
		extentTest.get().fail(result.getThrowable()); // print error message in Report
		
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver")
					.get(result.getInstance());
		} 
		catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
		
		String filepath = null;
		try {
			filepath = getScreenshot(result.getMethod().getMethodName(), driver); // Taking SCREENSHOT
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} // fetch testcase name which is failed
		extentTest.get().addScreenCaptureFromPath(filepath, result.getMethod().getMethodName());  // ATTACHING SS TO EXTENT REPORT
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onFinish(ITestContext context) {
		
		extent.flush();  //  It means that reports are generated.
		// if we'll miss it, all entries will be generated but report generation will be missed.
		
		
	}

}
