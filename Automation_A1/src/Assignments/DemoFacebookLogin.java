package Assignments;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoFacebookLogin {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[text()='Facebook']")).click();
		
		Set<String> allids = driver.getWindowHandles();
		
		for(String id:allids) {
			driver.switchTo().window(id);
		}		
		
		String url = driver.getCurrentUrl();
		if(url.equals("https://www.facebook.com/nopCommerce")) {
			driver.findElement(By.xpath("(//input[@name='email'])[2]")).sendKeys("abcde@gmail.com");
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Passwords@123");
			Thread.sleep(2000);
			
			driver.findElement(By.xpath("(//span[text()='Log in'])[2]")).click();	}
	}
}



