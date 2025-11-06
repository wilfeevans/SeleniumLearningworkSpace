package XMLParameter;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class XMLParameter {
	
	@Parameters({"browser", "URL"})
	@Test
	public void doLogin(String browser, String URL)
	{
		System.out.println(browser +"==============="+URL);
		
	}

}
