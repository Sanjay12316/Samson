package Assignments;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Redbus1 {
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.redbus.in/");
		
		// Verify Welcome page
		String url = driver.getCurrentUrl();
		System.out.println(url);
		
		if(url.equals("https://www.redbus.in/")) {
			System.out.println("Welome come page is displayed");
		}
		else {
			System.out.println("Welcome page is not displayed");
		}
		
		//Source code

	    String code = driver.getPageSource();
     	System.out.println(code);
     	
     	
     	//To capture height and width
     	
     	Dimension size = driver.manage().window().getSize();
     	System.out.println(size.getHeight());
     	System.out.println(size.getWidth());
     	
     	
     	// To capture position
     	Point position = driver.manage().window().getPosition();
     	
     	System.out.println(position.getX());
     	System.out.println(position.getY());
     	
     	
     	driver.quit();
     	
     	
	}

}
