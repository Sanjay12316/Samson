package xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnXpathByAxis {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("file:///C:/Users/DELL/Desktop/Movie.html");
		
		//COLLECTION
		WebElement cl = driver.findElement(By.xpath("//td[text()='Dhurandhar']//following-sibling::td[2]"));
		System.out.println("Collection of Dhurandhar is"+cl.getText());
		
		String col = driver.findElement(By.xpath("//td[text()='Toxic']//following-sibling::td[2]")).getText();
		System.out.println(col);
		
		String coll = driver.findElement(By.xpath("//td[text()='Youth']//following-sibling::td[2]")).getText();
		System.out.println(coll);
		
		//IMDB
		
		WebElement imd = driver.findElement(By.xpath("//td[text()='Toxic']//following-sibling::td[1]"));
		System.out.println(imd.getText());
		
		WebElement im = driver.findElement(By.xpath("//td[text()='Dhurandhar']//following-sibling::td[1]"));
		System.out.println(im.getText());
		
		WebElement imdb = driver.findElement(By.xpath("//td[text()='Youth']//following-sibling::td[1]"));
	    System.out.println(imdb.getText());
	
	    //POSITION
	    
	    WebElement pos = driver.findElement(By.xpath("//td[text()='Dhurandhar']//preceding-sibling::td"));
	    System.out.println(pos.getText());
	    
	    WebElement posi = driver.findElement(By.xpath("//td[text()='Toxic']//preceding-sibling::td"));
	    System.out.println(posi.getText());
	    
	    WebElement posit = driver.findElement(By.xpath("//td[text()='Youth']//preceding-sibling::td"));
	    System.out.println(posit.getText());
	    
	    
	    
	}

}
