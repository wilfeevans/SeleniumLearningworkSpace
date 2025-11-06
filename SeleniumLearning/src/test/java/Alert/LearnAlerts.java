package Alert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LearnAlerts {

	public static void main(String[] args) 
	{
		WebDriver driver= new ChromeDriver();
		Alert alert= driver.switchTo().alert();
		alert.dismiss();
		alert.accept();
		
	}

}
