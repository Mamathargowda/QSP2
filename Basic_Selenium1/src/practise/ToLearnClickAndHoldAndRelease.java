package practise;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearnClickAndHoldAndRelease {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://yonobusiness.sbi/login/yonobusinesslogin");
		driver.findElement(By.id("password")).sendKeys("mamatha@123");
		WebElement eyeicon = driver.findElement(By.xpath("//div[@class=\"showPassword shownhide\"]"));
		Actions act = new Actions(driver);
		act.clickAndHold(eyeicon).perform();
		Thread.sleep(2000);
		act.release(eyeicon).perform();
		Thread.sleep(2000);
		driver.quit();

	}

}
