package Assignments;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Iframe {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String time = LocalDateTime.now().toString().replace(":", "_");
		
		driver.get("https://demo.automationtesting.in/Frames.html");
		
		WebElement ele = driver.findElement(By.id("singleframe"));
		driver.switchTo().frame(ele);
		WebElement ele1 = driver.findElement(By.xpath("//input[@type='text']"));
		ele1.sendKeys("Selenium");
		
		File temp = ele1.getScreenshotAs(OutputType.FILE);
		File prem = new File("./screenShot/"+time+".png");
		FileHandler.copy(temp, prem);
		driver.switchTo().defaultContent();
		
		driver.findElement(By.xpath("(//a[@class='analystic'])[2]")).click();
		
		WebElement ele3 = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
		driver.switchTo().frame(ele3);
		WebElement ele4 = driver.findElement(By.xpath("//iframe[@style='float: left;height: 250px;width: 400px']"));
		driver.switchTo().frame(ele4);
		WebElement ele5 = driver.findElement(By.xpath("//input[@type='text']"));
		ele5.sendKeys("Automation");
		File temp1 = ele5.getScreenshotAs(OutputType.FILE);
		File prem1 = new File("./screenShot/"+time+".png");
		FileHandler.copy(temp1, prem1);
		
		driver.quit();
		
		
		
		
	


	}

}
