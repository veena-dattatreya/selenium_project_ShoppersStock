package crm.vtiger.genericUtility;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.IClass;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestNGMethod;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.model.Report;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import base.BaseClass;

public class ListenersUtility implements ITestListener, ISuiteListener {
	ExtentSparkReporter spark;
	public ExtentReports report;
	public ExtentTest test;
	JavaUtility j = new JavaUtility();

	public void TakeScreenShot(String failedmethodname) throws IOException {
		TakesScreenshot ts = (TakesScreenshot)ThreadLocalClassObject.getDriver();
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("Screenshot/" + failedmethodname + ".png");
		org.openqa.selenium.io.FileHandler.copy(src, dest);
	}

	@Override()
	public void onTestStart(ITestResult result) {
		System.out.println("test start");
		
		test = report.createTest(result.getMethod().getMethodName());
		System.out.println("test:"+result.getMethod().getMethodName());
		ThreadLocalClassObject.setTest(test);
	    test.log(Status.INFO, result.getMethod().getMethodName() + "    started");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override()
	public void onTestSuccess(ITestResult result) 
	{
		//Reporter.log("success");
		test.log(Status.PASS,result.getMethod().getMethodName()+"test is completed");
	}

	@Override()
	public void onTestFailure(ITestResult result) {

		String testname = result.getMethod().getMethodName();
		/*
		 * Reporter.log("fail"); String name=result.getMethod().getMethodName(); try {
		 * TakeScreenShot(name); } catch (IOException e) {
		 * 
		 * e.printStackTrace(); }
		 */

		TakesScreenshot ts = (TakesScreenshot)ThreadLocalClassObject.getDriver();
		String filepath = ts.getScreenshotAs(OutputType.BASE64);
		ThreadLocalClassObject.getTest().addScreenCaptureFromBase64String(filepath,result.getMethod().getMethodName()+ j.date());
		ThreadLocalClassObject.getTest().log(Status.FAIL,result.getMethod().getMethodName()+"===failed===");

	}

	@Override()
	public void onTestSkipped(ITestResult result) {
		Reporter.log("skipped");
	}

	@Override()
	public void onStart(ISuite suite) {
		Reporter.log("start");
		System.out.println("report configuration");
		spark = new ExtentSparkReporter("./AdvanceReport/report" + j.date() + "html");
		spark.config().setDocumentTitle("Organization creation");
		spark.config().setReportName("Org report");
		spark.config().setTheme(Theme.DARK);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os", "widows-11");
		report.setSystemInfo("Browser", "Chrome");

	}

	@Override()
	public void onFinish(ISuite suite) {
		System.out.println("save configuration or report backup");
		report.flush();

	}

}
