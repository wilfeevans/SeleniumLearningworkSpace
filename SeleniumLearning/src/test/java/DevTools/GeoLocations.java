package DevTools;

import java.util.Optional;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v138.emulation.Emulation;

public class GeoLocations {

	public static void main(String[] args)
	{
	
		ChromeDriver driver= new ChromeDriver();
		DevTools devtool = driver.getDevTools();
		devtool.createSession();
		
		devtool.send(Emulation.setGeolocationOverride(Optional.of(540000),Optional.of(64000),Optional.of(100),Optional.empty(),Optional.empty(),Optional.empty(),Optional.empty()));
		driver.get(" ");
		
		
		
		

	}

}
