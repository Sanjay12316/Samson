package Assignments;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ImplicitWaitShoppersStack {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String timestamp = LocalDateTime.now().toString().replace(":", "-");
		
		driver.get("https://shoppersstack.com/");
		driver.findElement(By.xpath("//img[@alt='iphone']")).click();
		
		driver.findElement(By.xpath("//input[@id='Check Delivery']")).sendKeys("560100");
		
		WebElement ele = driver.findElement(By.xpath("//input[@id='Check Delivery']"));
		File temp = ele.getScreenshotAs(OutputType.FILE);
		File perm = new File("./ScreenShots/"+timestamp+".png");
		FileHandler.copy(temp, perm);
		
		driver.findElement(By.xpath("//button[@id='Check']")).click();
		String text = driver.findElement(By.xpath("//p[@id='Check Delivery-helper-text']")).getText();
	    System.out.println(text);
	}

}
