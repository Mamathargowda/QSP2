package shadow_root;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingIFrame {

	public static void main(String[] args) {
	  WebDriver	driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://www.dream11.com");
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	  //driver.switchTo().frame("send-sms-iframe");
	  //driver.findElement(By.id("regEmail")).sendKeys("9871256");
	  driver.switchTo().frame(driver.findElement(By.id("send-sms-iframe")));
	  driver.findElement(By.id("regEmail")).sendKeys("9871256");
	  driver.quit();
	}

}
