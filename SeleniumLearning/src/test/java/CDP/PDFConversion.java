package CDP;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.Pdf;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.print.PrintOptions;

public class PDFConversion {

	public static void main(String[] args) throws IOException {
		
		ChromeDriver driver= new ChromeDriver();
		driver.get("https://selenium.dev");
		
		Pdf pdf=driver.print(new PrintOptions());
		Files.write(Paths.get(" "),OutputType.BYTES.convertFromBase64Png(pdf.getContent()));
		

	}

}
