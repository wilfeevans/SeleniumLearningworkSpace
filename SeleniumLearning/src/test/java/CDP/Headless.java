package CDP;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Headless {

	public static void main(String[] args) {
		
		ChromeOptions option= new ChromeOptions();
		option.addArguments("--headless");
		ChromeDriver driver= new ChromeDriver(option);
		driver.get("https://selenium.dev");
		System.out.println(driver.getTitle());

	}

}
