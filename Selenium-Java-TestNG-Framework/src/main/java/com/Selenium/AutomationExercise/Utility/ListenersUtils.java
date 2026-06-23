package com.Selenium.AutomationExercise.Utility;

import java.util.Date;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenersUtils implements ITestListener {
	protected ExtentReports report;
	protected ExtentTest test;

	public void onStart(ITestContext context) {
		System.out.println("===== LISTENER STARTED =====");
		// it executes when test method starts executing
		Date d = new Date();
		String date = d.toString().replace(":", "_");// to add date in the report
		// to generate report and configuring the report
		ExtentSparkReporter sparkReport = new ExtentSparkReporter("./reports/Automation" + date + ".html");
		sparkReport.config().setDocumentTitle("Automation Excerise");// Title on the HTML
		sparkReport.config().setReportName("Positive Testing");// Report Name
		sparkReport.config().setTheme(Theme.DARK);// Report Theme

		// To showcase the browser, OS and Application name in the report
		report = new ExtentReports();
		report.attachReporter(sparkReport);
		report.setSystemInfo("Application", "Automation Exercise");
		report.setSystemInfo("OS", "Mac");
		report.setSystemInfo("User name", System.getProperty("user.name"));
		String browser = context.getCurrentXmlTest().getParameter("browser");
		String browser1 = context.getCurrentXmlTest().getAllParameters().get("browser");
		report.setSystemInfo("Browser", browser1);

		List<String> includedGroups = context.getCurrentXmlTest().getIncludedGroups();
		if (!includedGroups.isEmpty()) {
			report.setSystemInfo("Groups", includedGroups.toString());
		}
	}

	public void onTestSuccess(ITestResult result) {
		// to invoke when test passes
		test = report.createTest(result.getClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS, "Test Case passed " + result.getName());
	}

	public void onTestFailure(ITestResult result) {
		// to invoke when test fails
		test = report.createTest(result.getClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL, "Test Case fail " + result.getName());
		// on failure below method will invoke and takes screenshot
		try {
			WebDriver driver =
			        (WebDriver) result.getTestContext()
			                          .getAttribute("driver");

			String screenshotPath =
			        new ScreenShotUtils().failure(driver,
			                                      result.getName());

			test.addScreenCaptureFromPath(screenshotPath);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void onTestSkipped(ITestResult result) {
		// to invoke when test skip
		test = report.createTest(result.getClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, "Test Case skipped " + result.getName());
	}

	public void onFinish(ITestContext context) {
		System.out.println("===== FLUSHING REPORT =====");
		report.flush();
	}

}
