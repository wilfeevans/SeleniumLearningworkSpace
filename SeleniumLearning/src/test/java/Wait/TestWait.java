package Wait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.mysql.cj.x.protobuf.MysqlxCrud.Collection;

public class TestWait {

	public static void main(String[] args) 
	{
	
		WebDriver driver = new ChromeDriver();
		WebElement ele = driver.findElement(By.xpath(" "));
		
		// implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		//explicit Wait
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		
		//fluent wait
		FluentWait<WebDriver> waits= new FluentWait<WebDriver>(driver)
				.pollingEvery(Duration.ofSeconds(10))
				.withMessage(" ")
				.withTimeout(Duration.ofSeconds(10));
		
		
		
				
				
		
				
		
		
		

	}

}
