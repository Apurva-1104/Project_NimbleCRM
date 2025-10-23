package com.nimble.crm.generic.listenerutility;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.nimble.crm.generic.webdriverutility.UtilityClassObject;

/**
 * This class is used for Report Configuration, Create Report, Take Backup of
 * Reports on Finishing the Test and Take Screenshot on Test Failure.
 * 
 * @author Apurva
 */
public class ListenerImplementation implements ITestListener, ISuiteListener {

	public static ExtentReports report;
	public ExtentTest test;

	/**
	 * This method is used for Report Configuration.
	 */
	public void onStart(ISuite suite) {
		System.out.println("Report configuration");
		//test.log(Status.INFO, "Report configuration");

		/* Spark Report configuration */
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report_" + time + ".html");
		spark.config().setDocumentTitle("CRM Test Suite Result");
		spark.config().setReportName("CRM Result");
		spark.config().setTheme(Theme.DARK);

		/* Add environment info and create test */
		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("BROWSER", "Chrome");
	}

	/**
	 * This method is used to Take Report Backup.
	 */
	public void onFinish(ISuite suite) {
		System.out.println("Report backup");
		report.flush();
	}

	/**
	 * This method is used to Create Test Report.
	 */
	public void onTestStart(ITestResult result) {
		System.out.println("======>"+ result.getMethod().getMethodName() + "===START===");
		ExtentTest test = report.createTest(result.getMethod().getMethodName());
		UtilityClassObject.setTest(test);
		test = report.createTest(result.getMethod().getMethodName());
	}

	/**
	 * This method is used to give Pass Log Status of Test.
	 */
	public void onTestSuccess(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		TakesScreenshot screenshot = (TakesScreenshot) UtilityClassObject.getDriver();;
		String filepath = screenshot.getScreenshotAs(OutputType.BASE64);
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		UtilityClassObject.getTest().addScreenCaptureFromBase64String(filepath, testname + "_" + time);
		UtilityClassObject.getTest().log(Status.PASS, "===>" + result.getMethod().getMethodName() + ">===END===");
	}

	/**
	 * This method is used to Take Screenshot on Test Failure.
	 */
	public void onTestFailure(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		TakesScreenshot screenshot = (TakesScreenshot) UtilityClassObject.getDriver();
		String filepath = screenshot.getScreenshotAs(OutputType.BASE64);
		String time = new Date().toString().replace(" ", "_").replace(":", "_");
		UtilityClassObject.getTest().addScreenCaptureFromBase64String(filepath, testname + "_" + time);
		UtilityClassObject.getTest().log(Status.FAIL, result.getMethod().getMethodName() + "===COMPLETED===");
	}
}
