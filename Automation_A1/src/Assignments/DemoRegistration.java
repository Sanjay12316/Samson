package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoRegistration {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.className("Register")).click();
		
		driver.findElement(By.id("gender-male")).click();
		
		driver.findElement(By.id("FirstName")).sendKeys("Sanju");
		
		driver.findElement(By.id("LastName")).sendKeys("Samson");
		
		driver.findElement(By.id("Email")).sendKeys("Sanjay123@gmail.com");
		
		
		driver.findElement(By.id("Password")).sendKeys("Passwords@123");
		driver.findElement(By.id("ConfirmPassword")).sendKeys("Passwords@123");
	    
		driver.findElement(By.id("register-button")).click();
		
		
		
	}

}
