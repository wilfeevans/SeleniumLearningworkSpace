package SeleniumTesting;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CountingLinks {

	public static void main(String[] args)
	{
	
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.wikipedia.org/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		List<WebElement> text = driver.findElements(By.tagName("a"));
		
		System.out.println("Count:"+text);
		
		for(WebElement count:text)
		{
			System.out.println(count.getText() +"=================="+count.getAttribute("href"));			
		}
		
		
		
	}

}
