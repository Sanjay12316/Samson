package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnXpathByMultipleAttributes {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//driver.get("https://www.amazon.in/");
		//Thread.sleep(2000);
		
		//driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("iphone 17 pro",Keys.ENTER);
		
		//String text = driver.findElement(By.xpath("")).getText();
		
	





























driver.get("https://www.flipkart.com/");

driver.findElement(By.xpath("(//input[contains(@title,'Search for Products')])[1]")).sendKeys("mobiles",Keys.ENTER);
driver.findElement(By.xpath("(//span[text()='mobiles']/../../../../..//div[text()='Bank Offer'])[1]")).click();
driver.findElement(By.xpath(""));
	}
}

