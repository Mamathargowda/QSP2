package shadow_root;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ToLearnShadowRoot {

	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		
		driver.findElement(By.xpath("//section[text()='Shadow Root Elements']")).click();
		driver.findElement(By.xpath("//section[text()='Shadow Root']")).click();
		Thread.sleep(2000);
		
		//finding shadow host for username
	    SearchContext host1 = driver.findElement(By.xpath("//form/div[1]")).getShadowRoot();
	    host1.findElement(By.cssSelector("input[type='text']")).sendKeys("avdf");
	    System.out.println(host1);
		
	    //finding shadow host for password
		SearchContext host2 = driver.findElement(By.xpath("//form/div[2]")).getShadowRoot();
		host2.findElement(By.cssSelector("input[type='text']")).sendKeys("123");
		
		//driver.quit();
		
	}

}
