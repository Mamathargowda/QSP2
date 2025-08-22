package practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnBooleanMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window();
		driver.get("https://www.instagram.com/");
		Thread.sleep(3000);	
		WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
		System.out.println("login butten is displayed?");
		System.out.println(loginBtn.isDisplayed());
		System.out.println("before entering the data login button is enabled?");
		System.out.println(loginBtn.isEnabled());
		driver.findElement(By.name("username")).sendKeys("abcd");
		driver.findElement(By.name("password")).sendKeys("123546");
		System.out.println("after entering the data");
		System.out.println(loginBtn.isEnabled());
		
	}


}
