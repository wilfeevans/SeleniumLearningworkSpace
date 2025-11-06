package Frames;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {
    public static void main(String[] args) {
        
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_win_frames");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // 1️⃣ Switch to the main result frame
        driver.switchTo().frame("iframeResult");
        
        // 2️⃣ Click the button to load the inner iframes
        driver.findElement(By.xpath("/html/body/button")).click();
        
        // 3️⃣ Locate the FIRST iframe inside iframeResult
        WebElement iframe = driver.findElement(By.xpath("(//iframe[contains(@src,'w3schools.com')])[1]"));
        
        // 4️⃣ Switch to that iframe
        driver.switchTo().frame(iframe);
        
        // 5️⃣ Now interact with elements inside this iframe
        driver.findElement(By.xpath("//a[text()='JAVASCRIPT']")).click(); // example action
        System.out.println("Clicked element inside the first iframe successfully!");
    }
}
