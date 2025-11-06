package XMLParameters;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class XMLParam {

	@Parameters({"browserss","URLs"})
	@Test
	public void learXML(String browser,String URL)
	{
	    	System.out.println(browser +"=============="+ URL);
		
	}
	
}
