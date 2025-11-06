package TakeScreenShot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FullScreenShot {
	
	public FirefoxDriver driver;
	
	public void fullScreenShot() throws IOException
	{
		driver= new FirefoxDriver();
		File source =driver.getFullPageScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, new File("./src/test/resources/ScreenShot/screenshot.pdf"));
		
		
	}

}
