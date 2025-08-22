package popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnHiddenDivisionPopup {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.makemytrip.com/");
		driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
		driver.findElement(By.xpath("//p[@data-cy='departureDate']")).click();
		
		for(;;) {
			try {
				driver.findElement(By.xpath("//div[text()='April 2025']/../..//p[text()='14']")).click();
				break;
			}catch (Exception e) {
			driver.findElement(By.xpath("//span[@aria-label='Next Month']")).click();
			}
		}
		//driver.quit();		
		
	}

}
