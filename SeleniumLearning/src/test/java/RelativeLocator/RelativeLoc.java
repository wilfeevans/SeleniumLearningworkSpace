package RelativeLocator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLoc {

	public static void main(String[] args) 
	{
		
		WebDriver driver = new ChromeDriver();
		driver.findElement(RelativeLocator.with(By.xpath(" ")).above(By.id(" ")).near(By.xpath(" ")));
		
	

	}

}
