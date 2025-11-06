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

public class ExtentReport {
	
	public ExtentSparkReporter htmlreport;
	public ExtentReports extent;
	public ExtentTest test;
	
	@BeforeTest
	public void SetUp()
	{
		htmlreport= new ExtentSparkReporter("./src/test/resources/ExtentReport/NewReport.html");
		htmlreport.config().setDocumentTitle("HTML Report");
		htmlreport.config().setEncoding("utf-8");
		htmlreport.config().setReportName("Wilfred");
		
		extent=new ExtentReports();
		extent.attachReporter(htmlreport);
		
		extent.setSystemInfo("Project Name", "Testing Project");
		extent.setSystemInfo("Environment","2.1");
		extent.setSystemInfo("Qa-Name","Wilfred");
	}
	
	
	@Test
	public void doRegistration()
	{
		test=extent.createTest("Do Registration");
		test.log(Status.PASS,"Username Entered");
		test.log(Status.PASS,"Password Entered");
	}

	@Test
	public void doLogin()
	{
		test=extent.createTest("Do Login Test");
		Assert.fail();		
	}
	
	@Test
	public void doSkip()
	{
		test=extent.createTest("Skip Test");
		throw new SkipException("Skipping Test Cases");
	}
	
	@AfterMethod
	public void getResults(ITestResult result)
	{
		if(result.getStatus()==ITestResult.SUCCESS)
		{
		String methodName = result.getMethod().getMethodName();
		Markup m=MarkupHelper.createLabel(methodName.toUpperCase() +":Pass",ExtentColor.GREEN);
		test.pass(m);
		}
		
		
		else if(result.getStatus()==ITestResult.FAILURE)
		{
		String methodName = result.getMethod().getMethodName();
		Markup m=MarkupHelper.createLabel(methodName.toUpperCase() +":Fail",ExtentColor.RED);
		test.fail(m);
		}
		
		else if(result.getStatus()==ITestResult.SKIP)
		{
		String methodName = result.getMethod().getMethodName();
		Markup m=MarkupHelper.createLabel(methodName.toUpperCase() +":Skip",ExtentColor.YELLOW);
		test.pass(m);
		}
		
	}
	
	
	@AfterTest
	public void tearDown()
	{
		extent.flush();
	}
	
	
}
