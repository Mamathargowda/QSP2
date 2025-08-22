package practise;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnLocator {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(5000);
		WebElement searchTF= driver.findElement(By.id("small-searchterms"));
		searchTF.sendKeys("Books");
		Thread.sleep(2000);
		driver.quit();
	}
	
}
