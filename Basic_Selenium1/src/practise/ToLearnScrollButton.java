package practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearnScrollButton {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.google.co.in");
		driver.findElement(By.xpath("//textarea[@title='Search']")).sendKeys("books", Keys.ENTER);
		driver.findElement(By.xpath("//div[text()='Images']")).click();
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 500).perform();
		Thread.sleep(2000);

	}

}
