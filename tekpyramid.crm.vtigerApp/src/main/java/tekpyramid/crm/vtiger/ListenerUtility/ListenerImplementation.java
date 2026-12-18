package tekpyramid.crm.vtiger.ListenerUtility;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import tekpyramid.crm.vtiger.GenericUtility.BaseClass;

public class ListenerImplementation implements ITestListener, ISuiteListener {
	public static ExtentReports extent;
	public static ExtentTest test;

	@Override
	public void onStart(ISuite suite) {
		System.out.println("=== Suite Started: " + suite.getName() + " ===");
	}

	@Override
	public void onFinish(ISuite suite) {
		System.out.println("=== Suite Finished: " + suite.getName() + " ===");
	}

	@Override
	public void onTestStart(ITestResult result) {
//		System.out.println("--- Test Context Started: " + result.getName() + " ---");
		System.out.println("=====" + result.getMethod().getMethodName() + "====");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
//		System.out.println("--- Test Context Finished: " + result.getName() + " ---");
		System.out.println("=====" + result.getMethod().getMethodName() + "==End==");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String methodName = result.getMethod().getMethodName();
		System.out.println("=====" + methodName + "==Failed==");

		test.log(Status.FAIL, methodName + " failed");
		test.log(Status.FAIL, result.getThrowable());

		// Replace 'sdriver' with your actual static WebDriver field name in BaseClass
		TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver;
		String base64 = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(base64, methodName);
	}

	@Override
	public void onTestSkipped(ITestResult result) {

	}

	@Override
	public void onStart(ITestContext context) {

	}

	@Override
	public void onFinish(ITestContext context) {

	}

}