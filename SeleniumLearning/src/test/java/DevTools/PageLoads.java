package DevTools;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class PageLoads {

	public static void main(String[] args) 
	{
	
		ChromeOptions option= new ChromeOptions();
		option.setPageLoadStrategy(PageLoadStrategy.EAGER);
		
		long start = System.currentTimeMillis();
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://flipkart.com");
		long stop = System.currentTimeMillis();
		long time = stop - start;
		System.out.println("Eager:" + time);
		
		

	}

}
