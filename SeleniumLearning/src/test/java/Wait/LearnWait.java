package Wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LearnWait {

	public static void main(String[] args)
	{
	
	//Implicit Wait	
	WebDriver driver= new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	//Explicit Wait
	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath(" ")));
	
	//Fluent Wait
	  Wait<WebDriver> waits=new FluentWait<WebDriver>(driver)
    		   .ignoring(ClassNotFoundException.class)
    		   .pollingEvery(Duration.ofSeconds(10))
    		   .withMessage("Sample Message")
    		   .withTimeout(Duration.ofSeconds(10));
    		   
    		   
    		   
       
    		   
			
	
	
		

	}

}
