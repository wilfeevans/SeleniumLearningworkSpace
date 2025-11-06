package TestNG;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class AssertLearn {

	public WebDriver driver;
	
	public static void main(String[] args) 
	{
		//SoftAssert
		
		SoftAssert asserts=new SoftAssert();
		asserts.assertEquals(false, false);
	    asserts.assertTrue(false);
		System.out.println("HI");
		
		
	   //

	}

}
