package CDP;

import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.chrome.ChromeDriver;

public class BadAuth {

	public static void main(String[] args) {
		
		   ChromeDriver driver= new ChromeDriver();
		   driver.register(UsernameAndPassword.of("admin","admin"));
		   driver.get("https://the-internet.herokuapp.com/basic_auth");

	}

}
