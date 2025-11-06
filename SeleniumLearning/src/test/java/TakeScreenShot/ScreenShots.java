package TakeScreenShot;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ScreenShots {
	
	public static WebDriver driver;
	
	public void getScreenShot() throws IOException
	{
		Date date= new Date();
		date.toString().replace(":","_").replace(" ","_");
		File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, new File("./src/test/resources/ScreenShot/Screenshot" +date +".jpeg"));
	}
	
	public void getElementScreenShot(WebElement ele) throws IOException
	{
		Date date= new Date();
		date.toString().replace(":","_").replace(" ","_");
		File source =ele.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, new File("./src/test/resources/Screenshot/screenshot" +date+".jpeg"));
			
	}

}
