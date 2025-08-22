package practise;

import org.openqa.selenium.Dimension;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetSizeMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		Thread.sleep(3000);
		WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
		Dimension sizeOfLogin = loginButton.getSize();
		System.out.println(sizeOfLogin);
		System.out.println(sizeOfLogin.getHeight());
		System.out.println(sizeOfLogin.getWidth());
	

	}

}
