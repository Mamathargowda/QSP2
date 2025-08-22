package practise;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLearnSelectClass {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/r.php");
		WebElement dayDropdown = driver.findElement(By.id("day"));
		WebElement monthDropdown = driver.findElement(By.id("month"));
		WebElement yearDropdown = driver.findElement(By.id("year"));
		
		Select daySel = new Select(dayDropdown);
		daySel.selectByIndex(23);
		
		Select monthSel = new Select(monthDropdown);
		monthSel.selectByValue("6");
		
		Select yearSel = new Select(yearDropdown);
		yearSel.selectByVisibleText("1990");
		
		boolean status = daySel.isMultiple();
		System.out.println(status);
		
		List<WebElement> allmonths = monthSel.getOptions();
		for(WebElement month: allmonths) {
			System.out.println(month.getText());
			Thread.sleep(1000);
		}
//		List<WebElement> allselected = yearSel.getAllSelectedOptions();
//		for(WebElement selected: allselected) {
//			System.out.println(selected.getText());
//			Thread.sleep(1000);
//		}
//		Thread.sleep(2000);
//		daySel.deselectAll();
		driver.quit();
		
	}

}
