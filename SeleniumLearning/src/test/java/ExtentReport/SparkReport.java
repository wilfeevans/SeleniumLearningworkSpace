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

public class SparkReport {
	
	public ExtentSparkReporter htmlreport;
	public ExtentReports extent;
	public ExtentTest test;
	
	@BeforeTest
	public void setUp()
	{
		htmlreport= new ExtentSparkReporter("./src/test/resources/ExtentReport/SampleReport.html");
		htmlreport.config().setDocumentTitle("QA Testing");
		htmlreport.config().setEncoding("utf-8");
		
		extent= new ExtentReports();
		extent.attachReporter(htmlreport);
		
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("QA-Name","Wilfred");
		extent.setSystemInfo("Version","2.1");
	}
	
	@Test
	public void doRegistration()
	{
		test=extent.createTest("Registration");
		test.log(Status.PASS,"Username Entered");
		test.log(Status.PASS,"Password Entered");
		
	}
	
	@Test
	public void doLogin()
	{
		test = extent.createTest("Do Login Test");
		Assert.fail("Failing Test Case");
	}
	
	@Test
	public void doSkip()
	{
	      test = extent.createTest("Do Skip test");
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
		Markup m=MarkupHelper.createLabel(methodName.toUpperCase() +":Fail", ExtentColor.RED);
		test.pass(m);	
		}
		
		else if(result.getStatus()==ITestResult.SKIP)
		{
		String methodName = result.getMethod().getMethodName();
		Markup m=MarkupHelper.createLabel(methodName.toUpperCase() +":Skip", ExtentColor.YELLOW);
		test.pass(m);	
		}
		
		
	}
	
	@AfterTest
	public void teardown()
	{
		extent.flush();
	}

}
