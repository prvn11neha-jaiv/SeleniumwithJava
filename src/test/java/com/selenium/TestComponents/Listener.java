package com.selenium.TestComponents;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.selenium.resources.ExtentReportNG;

public class Listener extends BaseTest implements ITestListener{
	ExtentTest test;
	ExtentReports extent=ExtentReportNG.getReportObject();
	@Override
	public void onTestStart(ITestResult result) {
		test=extent.createTest(result.getMethod().getMethodName());
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {
		//test.log(Status.PASS, "Test pass");
	}
	
	@Override
	public void onTestFailure(ITestResult result) {
		
		try {
			driver=(WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			String path=getScreenshot(result.getMethod().getMethodName(),driver);
			test.fail(result.getThrowable());
			test.addScreenCaptureFromPath(path,result.getMethod().getMethodName());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	@Override
	public void onFinish(ITestContext context) {
		//test.log(Status.PASS, "Test pass");
		extent.flush();
	}
}
