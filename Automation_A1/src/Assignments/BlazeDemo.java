package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BlazeDemo {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://blazedemo.com/");
		
		driver.findElement(By.xpath("//input[@value='Find Flights']")).click();	
		WebElement lowest = driver.findElement(By.xpath("//td[text()='$200.98']"));
		System.out.println(lowest.getText());
		driver.findElement(By.xpath("//td[text()='Aer Lingus']//preceding-sibling::td[2]")).click();
		
		driver.findElement(By.xpath("//input[@id='inputName']")).sendKeys("Sanjay V");
		
		driver.findElement(By.xpath("//input[@id='address']")).sendKeys("Address");
	    driver.findElement(By.xpath("//input[@id='city']")).sendKeys("Banglore");
	}

}
