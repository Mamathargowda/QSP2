package practise;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.io.FileHandler;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnTakesShotOfWebelement {

	public static void main(String[] args) throws InterruptedException, Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://flipkart.com");
		Thread.sleep(2000);
		
		WebElement logo = driver.findElement(By.xpath("//img[@title='Flipkart']"));
		//TakesScreenshot ts = (TakesScreenshot) driver;
		File src = logo.getScreenshotAs(OutputType.FILE);
		File dest = new File("./errorshots/youtube.png");
		FileHandler.copy(src, dest);
	}

}
