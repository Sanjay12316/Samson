package webdriverMths;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetWindwHandle {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.shoppersstack.com/products_page/51");
		
		Thread.sleep(40000);
		
		driver.findElement(By.id("compare")).click();
		
		String windid = driver.getWindowHandle();
		
		
	}

}
