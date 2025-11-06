package DevTools;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v137.security.Security;

public class DevToolss {

	public static void main(String[] args) 
	{
	
		  ChromeDriver driver= new ChromeDriver();
		  DevTools devtool = driver.getDevTools();
		  devtool.createSession();
		  
		  devtool.send(Security.enable());
		  devtool.send(Security.setIgnoreCertificateErrors(true));
		  driver.get("https://self-signed.badssl.com/");

	}

}
