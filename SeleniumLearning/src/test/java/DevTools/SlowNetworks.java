package DevTools;

import java.util.Optional;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v139.network.Network;
import org.openqa.selenium.devtools.v139.network.model.ConnectionType;

public class SlowNetworks {

	public static void main(String[] args) 
	{
	
		ChromeDriver driver= new ChromeDriver();
		DevTools devtool = driver.getDevTools();
		devtool.createSession();
		
		devtool.send(Network.enable(Optional.empty(),Optional.empty(), Optional.empty(), Optional.empty()));
        devtool.send(Network.emulateNetworkConditions(false, 54000,45000,35000,Optional.of(ConnectionType.CELLULAR3G),Optional.empty(), Optional.empty(), Optional.empty()));
        driver.get("https://flipkart.com");
		
		
		
		

	}

}
