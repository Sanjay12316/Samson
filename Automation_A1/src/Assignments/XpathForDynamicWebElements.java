package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathForDynamicWebElements {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://shoppersstack.com/");
		
	    driver.findElement(By.xpath("//span[text()='iphone']")).click();
	    WebElement ele = driver.findElement(By.xpath("(//h2[text()='apple']/../..//span[contains(text(),'₹')])[1]"));
	    
	    System.out.println(ele.getText());
	    

	}

}
