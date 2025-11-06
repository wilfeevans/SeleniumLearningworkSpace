package TakeScreenShot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FullPageScreen {
	
	public static FirefoxDriver driver;
	
	public static void main(String[] args) throws IOException 
	{
	     driver= new FirefoxDriver();
	     File screenshot=driver.getFullPageScreenshotAs(OutputType.FILE);
	     FileUtils.copyFile(screenshot, new File(" "));
	     

	}

}
