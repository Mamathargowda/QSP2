package popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToHandleMultiSelect {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapp.skillrary.com/");
		WebElement listBox = driver.findElement(By.id("cars"));
		Select sel = new Select(listBox);
		System.out.println(sel.isMultiple());
		sel.selectByVisibleText("Free ( 90 ) ");
		sel.selectByIndex(1);
		driver.quit();

	}

}
