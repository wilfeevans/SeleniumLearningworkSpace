package DevTools;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class PageLoad {

	static ChromeDriver driver;
    
	static ChromeOptions option;    
	
	public static void main(String[] args) 
	{
		option= new ChromeOptions();
		
	    option.setPageLoadStrategy(PageLoadStrategy.EAGER);
	       
	    
		long start = System.currentTimeMillis();
		driver= new ChromeDriver(option);
		driver.get("https://flipkart.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[2]/div[1]/div/div[1]/div/div/div/div/div[1]/a[5]/div/div/span/span")).click();
		long stop = System.currentTimeMillis();
        long time= stop - start;
        System.out.println("Eager:" +time);
		
        long start1 = System.currentTimeMillis();
		option.setPageLoadStrategy(PageLoadStrategy.NORMAL);
		driver= new ChromeDriver(option);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://flipkart.com");
		driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[2]/div[1]/div/div[1]/div/div/div/div/div[1]/a[5]/div/div/span/span")).click();
		long stop1 = System.currentTimeMillis();
        long times= stop1 - start1;
        System.out.println("Normal:" +times);
        
        
        getNoneLoad();
        
       }
	
	
	public static void getNoneLoad()
	{
		option= new ChromeOptions();
		long start2 = System.currentTimeMillis();
		option.setPageLoadStrategy(PageLoadStrategy.NONE);
		driver= new ChromeDriver(option);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://flipkart.com");
		driver.findElement(By.xpath("//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[2]/div[1]/div/div[1]/div/div/div/div/div[1]/a[5]/div/div/span/span")).click();
		long stop2 = System.currentTimeMillis();  
        long timess= stop2 - start2;
        System.out.println("None:" +timess);

		
	}

}
