package DevTools;

import java.util.List;
import java.util.Optional;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v137.network.Network;

import com.google.common.collect.ImmutableList;

public class BlockLists {

	public static void main(String[] args) 
	{
	
		ChromeDriver driver= new ChromeDriver();
		DevTools devtool=driver.getDevTools();
		devtool.createSession();
		
		devtool.send(Network.enable(Optional.empty(), Optional.empty(),Optional.empty()));
		devtool.send(Network.setBlockedURLs(ImmutableList.of("*.png","*.gif","*.jpeg","*.jpg")));
		driver.get("https://flipkart.com");
		driver.manage().window().maximize();
		
		
		

	}

}
