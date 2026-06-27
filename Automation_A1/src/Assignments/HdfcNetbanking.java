package Assignments;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HdfcNetbanking {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.hdfc.bank.in/");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//button[@aria-label='Login']")).click();
		driver.findElement(By.xpath("(//span[text()='NetBanking'])[2]")).click();
	
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("7662482335");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("Password@665");
		
	}
}	