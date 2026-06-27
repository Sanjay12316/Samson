package webdriverMths;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class ToLearngetPageSource {
	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		 
		String code = driver.getPageSource();
		System.out.println(code);
	}

}
