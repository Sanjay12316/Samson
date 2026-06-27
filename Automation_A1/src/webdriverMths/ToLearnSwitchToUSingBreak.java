package webdriverMths;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnSwitchToUSingBreak {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://shoppersstack.com/");
		Thread.sleep(40000);
		
		driver.findElement(By.id("compare")).click();
		
		Set<String> allwindids = driver.getWindowHandles();
		
		for(String id:allwindids) {
			driver.switchTo().window(id);
			
			String url = driver.getCurrentUrl();
			
			if(url.equals("https://www.flipkart.com/")) {
				break;
			}
		}
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.manage().window().minimize();
		Thread.sleep(3000);
		driver.manage().window().fullscreen();
		driver.quit();
	}
}
