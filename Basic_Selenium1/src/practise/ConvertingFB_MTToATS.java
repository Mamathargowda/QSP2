package practise;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConvertingFB_MTToATS {
	public static void main(String[] args) {
		String expectedLoginPageTitle = "Facebook – log in or sign up";
		String expectedUsername = "Mamatha";
		String expectedPassword = "mamatha@123";
		
		WebDriver driver = new ChromeDriver();
		System.out.println("Browser launched successfully");
		
		driver.manage().window().maximize();
		System.out.println("Browser maximized successfully");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://www.facebook.com/");
		
	}
	
	
	

}
