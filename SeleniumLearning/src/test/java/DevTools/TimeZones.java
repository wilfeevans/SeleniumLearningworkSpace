package DevTools;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v138.emulation.Emulation;

public class TimeZones {

	public static void main(String[] args) 
	{
	
		ChromeDriver driver= new ChromeDriver();
		DevTools devtool = driver.getDevTools();
		devtool.createSession();
		
		devtool.send(Emulation.setTimezoneOverride("EST"));
		driver.get(" ");
			
		
		

	}

}
