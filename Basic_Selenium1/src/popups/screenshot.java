package popups;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class screenshot {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://flipkart.com");
//		TakesScreenshot tks = (TakesScreenshot) driver;
//		File src = tks.getScreenshotAs(OutputType.FILE);
//		File dest = new File("./errorshots/flipkart.png");
//		FileHandler.copy(src, dest);
		
		File src1 = driver.findElement(By.xpath("//img[@title='Flipkart']")).getScreenshotAs(OutputType.FILE);		
		File dest1 = new File("./errorshots/flipkartele.png");
		FileHandler.copy(src1, dest1);
	}

}
