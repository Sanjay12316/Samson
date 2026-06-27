package xpath;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ByIndex {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Twitter']")).click();
		
		Set<String> allids = driver.getWindowHandles();
		
			for(String id:allids) {
				driver.switchTo().window(id);
			}		
			String url = driver.getCurrentUrl();
			if(url.equals("https://x.com/nopCommerce")) {
				driver.findElement(By.xpath("//span[text()='Create account']")).click();
				Thread.sleep(3000);
				
				driver.findElement(By.xpath("(//span[text()='Email or username'])[2]")).sendKeys("sanjay123@gmail.com");
			}	

	}	

}

