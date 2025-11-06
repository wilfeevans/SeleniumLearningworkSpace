package CDP;

import java.util.Collections;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RemoveInfoBars {

	public static void main(String[] args) 
	{
	
		ChromeOptions option= new ChromeOptions();
		option.setExperimentalOption("excludeSwitches",Collections.singletonList("enable-automation"));
		ChromeDriver driver= new ChromeDriver(option);
		driver.get("https://selenium.dev");
		driver.manage().window().maximize();
		
		
		
		

	}

}
