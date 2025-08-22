package practise;

import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetLocationMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		Thread.sleep(3000);
		WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
		Point locOfPoint = loginButton.getLocation();
		System.out.println(locOfPoint);
		System.out.println(loginButton.isSelected());
		System.out.println(loginButton.isDisplayed());
		System.out.println(loginButton.isEnabled());
		int css = loginButton.getSize().g
		System.out.println(css);
		driver.quit();

	}

}
