package utilities;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Base.ProjectLevelSetup;


public class Report implements ITestListener {
	private ExtentSparkReporter sparkReporter;
	private ExtentReports extent;
	private static ThreadLocal<ExtentTest> extentTest ;
	 
	 @Override
	 public void onStart(ITestContext context)
	 {
	     String path=System.getProperty("user.dir") + "\\reports\\listenerReport.html";
	     sparkReporter = new ExtentSparkReporter(path);
	     sparkReporter.config().setDocumentTitle("Automation Listener Extent Report Demo");
	     sparkReporter.config().setReportName("Functional Testing");
	     sparkReporter.config().setTheme(Theme.STANDARD);


	     extent = new ExtentReports();
	     extent.attachReporter(sparkReporter);
	     extent.setSystemInfo("Computer Name", "LocalHost");
	     extent.setSystemInfo("Tester Name", "Rushikesh Kathar");
	     extent.setSystemInfo("Browser Name", "Chrome");
	     extent.setSystemInfo("OS Name", "Wind 64 Bit");
	     
	  
	     extentTest= new ThreadLocal<ExtentTest>();
	 }

	 @Override
	 public void onTestStart(ITestResult result)
	 {
	 	// Create a new test in the ExtentReports and assign it to the test variable
	 	ExtentTest test = extent.createTest(result.getName());

	 	// Store the test object in the ThreadLocal object, mapping it to the unique thread ID
	 	extentTest.set(test);
	 }

	 @Override
	 public void onTestSuccess(ITestResult result)
	 {// Log a pass status for the test
	     extentTest.get().log(Status.PASS, "Test Case Passed: " + result.getName());
	 }

	 @Override
	 public void onTestFailure(ITestResult result)
	 { 
	     extentTest.get().log(Status.FAIL, "Test Case Failed: " + result.getName());
	     extentTest.get().log(Status.FAIL, "Reason: " + result.getThrowable());
	     extentTest.get().log(Status.FAIL, "Test failed");
			extentTest.get().log(Status.FAIL, result.getThrowable());

			
			Object testClass = result.getInstance();
			WebDriver driver = ((ProjectLevelSetup) testClass).driver;

			if (driver != null) {
				String screenshotPath = ((ProjectLevelSetup) testClass).captureScreenshot(result.getMethod().getMethodName());
				extentTest.get().addScreenCaptureFromPath(screenshotPath);
			} else {
				extentTest.get().log(Status.WARNING, "⚠ WebDriver is null; screenshot not captured.");
			}
		}
	 

	 @Override
	 public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	    
	 }

	 
	 @Override
	 public void onTestSkipped(ITestResult result)
	 {
	     extentTest.get().log(Status.SKIP, "Test Case Skipped: " + result.getName());
	    extentTest.get().log(Status.SKIP, "Reason: " + result.getThrowable());
	     
	     
	     
	 }

	 @Override
	 public void onFinish(ITestContext context)
	 {
	     extent.flush();
	 }
	}

