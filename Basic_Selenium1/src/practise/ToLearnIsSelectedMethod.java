package practise;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnIsSelectedMethod {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window();
		driver.get("https://demoapp.skillrary.com/");
		Thread.sleep(3000);
		WebElement option = driver.findElement(By.xpath("//option[text()='INR 300 - INR 399 ( 1 ) ']"));
		System.out.println("before selecting the option");
		System.out.println("option is selected?" +option.isSelected());
		option.click();
		System.out.println("after selecting the option");
		System.out.println(option.isSelected());
		//driver.quit();
		
	}

}
