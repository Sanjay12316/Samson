package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbhiBus {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.abhibus.com/");
		
		driver.findElement(By.xpath("//input[@placeholder='Leaving From']")).sendKeys("bengaluru",Keys.ENTER);
		
		driver.findElement(By.xpath("//input[@placeholder='Going To']")).sendKeys("mysuru",Keys.ENTER);
		
		driver.findElement(By.xpath("//span[text()='Search']")).click();
		
		
	   List<WebElement> busname = driver.findElements(By.xpath("//h5"));
	   for(WebElement ele:busname) {
		   String name=ele.getText();
		   System.out.println(name);
	   }
		
	}

}
