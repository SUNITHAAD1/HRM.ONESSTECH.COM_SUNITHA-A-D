package ONESTTECH_LISTENER_IMPLEMENTATION;

import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import ONESTTECH_BASECLASS.Baseclass;
import ONESTTECH_WEBDRIVERUTILITY.UtilityClassObject;

public class ListenerImpl implements ISuiteListener, ITestListener
{
	public  ExtentReports extent;
	public  ExtentTest test;
	String time = LocalDateTime.now().toString().replaceAll(" ", "_").replaceAll(":", "_");
	
	 
	@Override
	public void onStart(ISuite suite) {

		System.out.println("Isuite onStart________ : "+suite.getName());
		ExtentSparkReporter spark= new ExtentSparkReporter("./AdvanceReports/report_"+time +".html");
		spark.config().setReportName("CRM APPLICATION");
		spark.config().setDocumentTitle("Extendened REport");
		spark.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(spark);
		extent.setSystemInfo("OS", "Windows");
		extent.setSystemInfo("Browser", "Chrome");
		extent.setSystemInfo("Tester", "Sunitha");
	       
			}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println(" Isuite onFinish________: "+suite.getName());
		test.log(Status.INFO, "----------------------------------------------------suite level extent report started-----------------------------");
		
	}

	
	@Override
	public void onStart(ITestContext context) {
		System.out.println(" ITestContext -Test onStart______: "+context.getName());
		
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
		System.out.println(" ITestContext -Test onFinish______ :  "+context.getName());
		
			}



	@Override
	public void onTestStart(ITestResult result) {
		System.out.println(" ITestResult -Test onTestStart________:"+result.getName());
		
		test=extent.createTest("HRM -ONESSTECH APPLICATION");
		
		test.log(Status.INFO, "------------------------------------------------------------suite level extent report started-----------------------------");
		test.log(Status.INFO, "TEST SCRIPT STATED EXECUTION");
	
	}
	

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println(" ITestResult - onTestSuccess...........:"+result.getMethod());
		String name = result.getName();
		TakesScreenshot ts=(TakesScreenshot)Baseclass.sdriver;
		String filepath = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(filepath, name + "__" + time);
		
		test.log(Status.PASS, "TEST CASE PASS");
		
		System.out.println("ITestResult - onTestSuccess_______: "+result.getName());
	}
	

	@Override
	public void onTestFailure(ITestResult result) {
				//LocalDateTime is a Static method
				//LocalDateTime.now()				- It contains .new method
				//LocalDateTime.now().toString()     - convert time and millsec details into string type
				// output   of time and milli sec   2025-10-11T15:34:20.035607400
				//LocalDateTime.now().toString().replace(':', '-')    - File name doesn't suppot : so we are replacin with -
				//TakesScreenshot- we need to take time along with mill seconds.
				
		
		System.out.println(" ITestResult - onTestFailure________:"+result.getName());
		String name = result.getName();
		TakesScreenshot ts=(TakesScreenshot)Baseclass.sdriver;
		String filepath = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(filepath, name + "__" + time);
		test.log(Status.FAIL, "Test case failed");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println(" ITestResult - onTestFailedButWithinSuccessPercentage______: "+result.getName());
		test.log(Status.FAIL, "Test failedButWithinSuccessPercentage");
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
		System.out.println("ITestResult - onTestFailedWithTimeout________"+result.getName());
		test.log(Status.FAIL, "TestFailedWithTimeout");
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		System.out.println(" ITestResult - onTestSkipped_____: "+result.getName());
		test.log(Status.SKIP, "TestSkipped");
	}
		
		
	

		

}
