package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnXpathByContains {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		//driver.get("https://www.flipkart.com/");
		
		//driver.findElement(By.xpath("(//input[contains(@title,'Search for')])[1]")).sendKeys("phone");
		
		driver.get("https://demowebshop.tricentis.com/");
		
		String text = driver.findElement(By.xpath("//div[contains(text(),'Copyright')]")).getText();
		System.out.println(text);
	}

}
