package practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class ToLearnRelativeLocatorEx {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement searchTxt = driver.findElement(By.xpath("//input[@value='Search store']"));
		searchTxt.sendKeys("mobile");
		driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(searchTxt)).click();
	}

}
