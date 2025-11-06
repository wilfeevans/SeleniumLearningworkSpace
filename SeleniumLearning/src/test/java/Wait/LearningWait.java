package Wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LearningWait {

	public static void main(String[] args) 
	{
	    WebDriver driver= new ChromeDriver();
	    
	    
	    //Implicit wait
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    
	    WebElement ele= driver.findElement(By.xpath(" "));
	    //Explicit Wait
	    WebDriverWait   wait= new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(ele));
	    
	    //fluentwait
	   FluentWait<WebDriver>  fwait= new FluentWait<WebDriver>(driver);
	   fwait.ignoring(ClassCastException.class);
	   fwait.pollingEvery(Duration.ofSeconds(10));
	   fwait.withTimeout(Duration.ofSeconds(10));
	    
	    
	    
	    
	    
		
		
		
		

	}

}
