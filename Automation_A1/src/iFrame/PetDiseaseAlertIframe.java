package iFrame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PetDiseaseAlertIframe {
	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://petdiseasealerts.org/");
		driver.findElement(By.xpath("//a[text()='Go to maps']")).click();
		
		driver.switchTo().frame("//iframe[@id='map-instance-18244']");
		driver.findElement(By.id("montana")).click();
		
	}

}
