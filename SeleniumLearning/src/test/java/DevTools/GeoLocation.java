package DevTools;


import java.util.Optional;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v137.emulation.Emulation;
import org.openqa.selenium.devtools.v137.network.Network;

public class GeoLocation {

	public static void main(String[] args) 
	{
	    ChromeDriver driver= new ChromeDriver();
	    DevTools devtool= driver.getDevTools();
	    devtool.createSession();

	    devtool.send(Emulation.setGeolocationOverride(Optional.of(51.5072),Optional.of(0.1276),Optional.of(100),Optional.empty(),Optional.empty(),Optional.empty(),Optional.empty()));
	    driver.get("https://gps-coordinates.org/my-location.php");

	}

}
