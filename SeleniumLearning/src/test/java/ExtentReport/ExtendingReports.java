package ExtentReport;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class ExtendingReports 
{
	
	ExtentSparkReporter extentreports;
	ExtentReports reports;
	ExtentTest test;
	
	@BeforeTest
	public void getReport()
	{
		extentreports= new ExtentSparkReporter("./src/test/resources/ExtentReports/SampleTest.html");
		extentreports.config().setDocumentTitle("Automation Testing");
		extentreports.config().setEncoding("utf-8");
		
		reports= new ExtentReports();
		reports.attachReporter(extentreports);
		reports.setSystemInfo("Project Name","Automation");
		reports.setSystemInfo("Version","Automation 2.1");
		reports.setSystemInfo("Author","Wilfred");
			
	}
	
	
	@Test
	public void doRegistration()
	{
		test = reports.createTest("Pass Test");
		test.log(Status.PASS, "Enter User Name");
		test.log(Status.PASS,"Enter Password");
		test.pass("Test Case Passed");		
	}
	
	@Test
	public void doLogin()
	{
		test = reports.createTest("Fail Test");
		Assert.fail("Failing Test Cases");
	}
	
	@Test
	public void doSkip()
	{
		test = reports.createTest("Skip Test");
		throw new SkipException("Skipping Test Cases");
	}
	
	
	@AfterMethod
	public void getResult(ITestResult result)
	{
	    	if(result.getStatus()==ITestResult.SUCCESS)
	    	{
	    		String methodName = result.getMethod().getMethodName();
	    		Markup m=MarkupHelper.createLabel(methodName.toUpperCase() +":Pass", ExtentColor.GREEN);
	    		test.pass(m);
	    	}
		
	    	else if(result.getStatus()==ITestResult.FAILURE)
	    	{
	    		String methodName = result.getMethod().getMethodName();
	    		Markup m=MarkupHelper.createLabel(methodName.toUpperCase() +":Fail", ExtentColor.YELLOW);
	    		test.fail(m);
	    	}
		
	    	else if(result.getStatus()==ITestResult.SKIP)
	    	{
	    		String methodName = result.getMethod().getMethodName();
	    		Markup m=MarkupHelper.createLabel(methodName.toUpperCase() +":Pass", ExtentColor.RED);
	    		test.skip(m);
	    	}
		
		
	}
	
	@AfterTest
	public void tearDown()
	{
		reports.flush();
		
	}

}
