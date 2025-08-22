package testng;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ToLearnParallelExecution1 {
	@Test(groups = "RegressionTest")
	
		public void selected() throws InterruptedException {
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
			driver.quit();
			
			
		}

}
