package com.selenium.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportNG {

	
	public static ExtentReports getReportObject() {
		
		String htmlFile=System.getProperty("user.dir")+"//target//report//index.html";
		ExtentSparkReporter reporter=new ExtentSparkReporter(htmlFile);
		reporter.config().setReportName("Selenium automation reort");
		reporter.config().setDocumentTitle("Test result");
		
		ExtentReports extent=new ExtentReports();
		extent.attachReporter(reporter);
		return extent;
		
	}
}
