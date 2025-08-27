package listeners;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.Listeners;

import BaseClass.BaseClass;
import genericUtility.JavaUtility;

public class ListenerImplementationClass implements ISuiteListener, ITestListener{
	
	@Override
	public void onStart(ISuite suite) {
	Reporter.log("Report Configuration", true);
	}
	@Override
	public void onFinish(ISuite suite) {
	Reporter.log("Report Back up", true);
	}
	@Override
	public void onTestStart(ITestResult result) {
	String tcName =result.getMethod().getMethodName();

	Reporter.log("==========Execution of testcase "+tcName+" is Started==========", true);
	}
	@Override
	public void onTestSuccess(ITestResult result) {
	String tcName =result.getMethod().getMethodName();

	Reporter.log("==========Test case"+tcName+" is SUCCESS==========", true);

	}
	@Override
	public void onTestFailure(ITestResult result) {
	JavaUtility jutil= new JavaUtility();
	String time =jutil.getSystemDateAndTimeForSS();

	String tcName =result.getMethod().getMethodName();

	Reporter.log("=========Test case "+tcName+"is FAILURE==========", true);
	TakesScreenshot tks=(TakesScreenshot)BaseClass.sDriver;

	File temp =tks.getScreenshotAs(OutputType.FILE);

	File perm= new File("./errorShots/"+tcName+time+".png");

	try {
	FileHandler.copy(temp, perm);
	} catch (IOException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
	}

	}
	@Override
	public void onTestSkipped(ITestResult result) {
	String tcName =result.getMethod().getMethodName();

	Reporter.log("==========Test case"+tcName+" is SKIPPED==========", true);
	}
}

	