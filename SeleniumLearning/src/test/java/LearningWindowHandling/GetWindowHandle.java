package LearningWindowHandling;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandle {
	
	public static void main(String[] args) 
	{
		
	  WebDriver driver= new ChromeDriver();
	  driver.get("https://www.qa.way2automation.com/");
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.findElement(By.xpath("(//a[contains(text(),\"ENTER TO THE TESTING WEBSITE\")])[2]")).click();
	  
	  Set<String> win = driver.getWindowHandles();
	  Iterator<String> itr=win.iterator();
      String win1 = itr.next();
      driver.switchTo().window(win1);
      System.out.println(driver.getTitle());
      driver.findElement(By.xpath("//img[contains(@alt,'frames-and-windows')]")).click();
      
      Set<String> wind = driver.getWindowHandles();
      Iterator<String> itrs=wind.iterator();
      String wins1 = itrs.next();
      String wins2 = itrs.next();
      driver.switchTo().window(wins2);
      System.out.println(driver.getTitle());
      driver.findElement(By.xpath("//a[contains(text(),'Open Multiple Windows')]")).click();
      System.out.println(driver.getTitle());
      
      WebElement frameElement= driver.findElement(By.xpath("(//iframe[@class=\"demo-frame\"])[4]"));
      driver.switchTo().frame(frameElement);
      driver.findElement(By.linkText("Open multiple pages")).click();
      
      
      Set<String> window = driver.getWindowHandles();
      Iterator<String> itra=window.iterator();
      String winds1 = itra.next();
      String winds2 = itra.next();
      String winds3 = itra.next();
      
      driver.switchTo().window(winds3);
      driver.findElement(By.linkText("Open Window-1")).click();
      System.out.println(driver.getTitle());
      
      
      Set<String> windows = driver.getWindowHandles();
      Iterator<String> itras=windows.iterator();
      String windss1 = itras.next();
      String windss2 = itras.next();
      String windss3 = itras.next();
      String windss4 = itras.next();
      driver.switchTo().window(windss4);
      driver.findElement(By.linkText("Open Window-2")).click();
      System.out.println(driver.getTitle());
      
      
      
      
      
      
      
      
      
		
		
	}
	
	

}
