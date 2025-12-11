package listener;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import config.BaseClass;

public class ListenerImplementation implements ITestListener, ISuiteListener{
	ExtentReports report;
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log("execution started", true);
		test=report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO,result.getMethod().getMethodName()+" executio styarted");
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log("execution completed successfully", true);
		test.log(Status.PASS,result.getMethod().getMethodName()+" execution completed");

		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testcasename=result.getMethod().getMethodName();
		test.log(Status.FAIL,result.getMethod().getMethodName()+" execution failed");

		Date d=new Date();
		String newdate=d.toString().replace(" ", "_").replace(":", "_");
		System.out.println(d);
		TakesScreenshot ts=(TakesScreenshot)BaseClass.sdriver;
		String file=ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(file,testcasename+newdate);
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("execution skipped", true);
		test.log(Status.SKIP,result.getMethod().getMethodName()+" execution skipped");

		
	}

	@Override
	public void onStart(ISuite suite) {
		Date d=new Date();
		String newdate=d.toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark=new ExtentSparkReporter("./Report/Ninza_"+newdate+".html"); 
		spark.config().setDocumentTitle("Reports");
		spark.config().setReportName("CEMNinza");
		spark.config().setTheme(Theme.DARK);
		
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os", "window");
		report.setSystemInfo("browser", "chrome");
		
	}

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
		
	}
	
	

}
