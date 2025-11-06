package CDP;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class MobileView {

	public static void main(String[] args) 
	{
	
		   Map<String,String> mobile= new HashMap<String,String>();
		   mobile.put("deviceName","iPhone X");
		   ChromeOptions option= new ChromeOptions();
		   option.setExperimentalOption("mobileEmulation", mobile);
		   ChromeDriver driver= new ChromeDriver(option);
		   driver.get("https://selenium.dev");
		
		

	}

}
