package DevTools;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v137.network.Network;
import org.openqa.selenium.devtools.v137.network.model.Headers;

public class ReqResps {

	public static void main(String[] args) 
	{
	
		ChromeDriver driver= new ChromeDriver();
		DevTools devtool = driver.getDevTools();
		devtool.createSession();
		
		devtool.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));
		devtool.addListener(Network.requestWillBeSent(), request ->{
			
		Headers header =  request.getRequest().getHeaders();
		
		     header.forEach((key,value) ->{
		    	 
		    	           System.out.println(key + " : " + value);
		    	 
		     });
			
		});
		
		devtool.addListener(Network.responseReceived(), response ->{
			
			Headers header =  response.getResponse().getHeaders();
			
			     header.forEach((key,value) ->{
			    	 
			    	           System.out.println(key + " : " + value);
			    	 
			     });
				
			});
			
		Map map= new HashMap();
		map.put("Name","Wilfred");
		map.put("Designation","Manager");
		
		Headers header = new Headers(map);
		devtool.send(Network.setExtraHTTPHeaders(header));
		driver.get(" ");
		

	}

}
