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

public class MyExtentReport
{
	
	public ExtentSparkReporter extentReport;
	public ExtentReports reports;
	public ExtentTest test;
	
	@BeforeTest
	public void getReport()
	{
		extentReport = new ExtentSparkReporter("./src/test/resources/ExtentReport/ExtentReports1232.html");
		extentReport.getConf().setDocumentTitle("QA-Automation");
		extentReport.getConf().setEncoding("utf-8");
		
		reports = new ExtentReports();
		reports.attachReporter(extentReport);
		reports.setSystemInfo("Author","Wilfred");
		reports.setSystemInfo("Version","1.2");
		reports.setSystemInfo("Module","QA-Module");
	}
	
	@Test
	public void doRegistration()
	{
		test = reports.createTest("Registration");
		test.log(Status.PASS, "UserName");
		test.log(Status.PASS,"Password");
		test.pass("Do Registration");		
	}
	
	@Test
	public void doLogin()
	{
		test =reports.createTest("Do-Login");
		Assert.fail();
	}
	
	@Test
	public void doSkip()
	{
		test = reports.createTest("Do-Skip");
		throw new SkipException("Skipping Test Case");
	}
	
	@AfterMethod
	public void getResult(ITestResult result)
	{
		    if(result.getStatus() == ITestResult.SUCCESS)
		    {
		    	   String methodname = result.getMethod().getMethodName();
		    	   Markup m =MarkupHelper.createLabel(methodname.toUpperCase() +":Pass", ExtentColor.GREEN);
		    	   test.pass(m);
		    }
		    
		    else if(result.getStatus() == ITestResult.FAILURE)
		    {
		    	   String methodname = result.getMethod().getMethodName();
		    	   Markup m =MarkupHelper.createLabel(methodname.toUpperCase() +":Pass", ExtentColor.YELLOW);
		    	   test.fail(m);
		    }
		    
		    else if(result.getStatus() == ITestResult.SKIP)
		    {
		    	   String methodname = result.getMethod().getMethodName();
		    	   Markup m =MarkupHelper.createLabel(methodname.toUpperCase() +":Pass", ExtentColor.RED);
		    	   test.skip(m);
		    }
	}
	
	@AfterTest
	public void tearDown()
	{
		reports.flush();
		System.out.println("Report Created Successfully");
	}
	
	
	
	

}
