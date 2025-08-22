package practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnXpathBySurroundings {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shoppersstack.com/");
		Thread.sleep(15000);
		//driver.findElement(By.xpath("//span[contains(text(),'FASHION2WEAR ')]/../..//button[@id='addToCart']")).click();
		driver.findElement(By.xpath("//span[contains(text(),'FASHION2WEAR ')]/../..//button[@id='addToCart']")).click();
	}

}
//span[contains(text(),'Boys Printed Pure Cotton ')]/../..//button[@id='addToCart']