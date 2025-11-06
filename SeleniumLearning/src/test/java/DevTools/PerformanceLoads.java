package DevTools;

import java.util.List;
import java.util.Optional;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v139.performance.Performance;
import org.openqa.selenium.devtools.v139.performance.Performance.EnableTimeDomain;
import org.openqa.selenium.devtools.v139.performance.model.Metric;

public class PerformanceLoads {

	public static void main(String[] args) 
	{
		ChromeDriver driver= new ChromeDriver();
		DevTools devtool = driver.getDevTools();
		devtool.createSession();
		
		devtool.send(Performance.enable(Optional.of(EnableTimeDomain.TIMETICKS)));
		List<Metric> metrics =devtool.send(Performance.getMetrics());
		metrics.forEach( Metric ->{
			  
			System.out.println(Metric.getName() +" "+ Metric.getValue());
			    
		});
		
		driver.get("https://flipkart.com");

	}

}
