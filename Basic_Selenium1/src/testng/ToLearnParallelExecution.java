package testng;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ToLearnParallelExecution {
	@Test(groups = "SmokeTest")
	
		public void attribute() throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://demowebshop.tricentis.com/");
			Thread.sleep(2000);
			driver.findElement(By.id("small-searchterms")).sendKeys("books");
			driver.findElement(By.xpath("//input[@value='Search']")).click();
		}

	}


