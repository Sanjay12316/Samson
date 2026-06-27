package Dropdowns;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLEearnDeselect {
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("file:///C:/Users/DELL/Desktop/DropdownSelect.html");
		WebElement dropdown1 = driver.findElement(By.id("Countries"));
		Select sel = new Select(dropdown1);
		
		sel.selectByIndex(1);
		sel.deselectByIndex(1);
		
		sel.selectByValue("6");
		sel.deselectByValue("6");
		
		sel.selectByVisibleText("USA");
		sel.deselectByVisibleText("USA");
		
		sel.selectByIndex(5);
		sel.deselectAll();
	}

}
