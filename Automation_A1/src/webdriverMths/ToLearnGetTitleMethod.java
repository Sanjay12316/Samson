package webdriverMths;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetTitleMethod {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.flipkart.com/");
	
	 @Nullable
	String title = driver.getTitle();
    System.out.println(title);
    
    if(title.equals("Online Shopping India Mobile, Cameras, Lifestyle &amp; more Online @ Flipkart.com")) {
    	System.out.println("Wp is displayed");
}
}
}
