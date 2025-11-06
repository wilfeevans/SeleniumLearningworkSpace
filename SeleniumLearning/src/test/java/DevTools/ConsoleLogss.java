package DevTools;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v139.log.Log;

public class ConsoleLogss {

	public static void main(String[] args) 
	{
	
		ChromeDriver driver= new ChromeDriver();
		DevTools devtool = driver.getDevTools();
		devtool.createSession();
		
		devtool.send(Log.enable());
		devtool.addListener(Log.entryAdded(), entry ->{
			
			System.out.println(entry.getSource());
			System.out.println(entry.getText());
			System.out.println(entry.getNetworkRequestId());
			
		});
			
			driver.get("https://flipkart.com");
		
		
		
		

	}

}
