package pageOfModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage {
	@FindBy(partialLinkText = "Books")
	private WebElement bookslink;
	
	HomePage(WebDriver driver){
	}

}
