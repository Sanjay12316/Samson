package testNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
	public static WebDriver driver;
	
	@BeforeClass
	public void openBrowser() {
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demowebshop.tricentis.com/");
	}
	
	@BeforeMethod
	
	public void Login() {
		driver.findElement(By.xpath("//a[.='Log in']")).click();
		driver.findElement(By.id("Email")).sendKeys("sanjay.avr005@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Sanjay@123");
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
	}
    
	@AfterMethod
	
	public void loguot() {
		driver.findElement(By.linkText("Log out")).click();
	}
	@AfterClass
	
	public void closeBrowser() {
		driver.quit();
	}
}
