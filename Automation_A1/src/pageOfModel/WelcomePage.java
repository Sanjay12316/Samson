package pageOfModel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class WelcomePage {
	
	//Declaration
	@FindBy(linkText = "Register")
	private WebElement reglink;
	
	@FindBy(linkText = "Log in")
	private WebElement loginlink;
	
	@FindBy(id = "small-searchterms")
	private WebElement searchfield;
	
	@FindBy(className = "button-1 search-box-button")
	private WebElement searchbtn;
	
	
	//Initialization
	public WelcomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	//calling getter methods
	public WebElement getReglink() {
		return reglink;
	}


	public WebElement getLoginlink() {
		return loginlink;
	}


	public WebElement getSearchfield() {
		return searchfield;
	}


	public WebElement getSearchbtn() {
		return searchbtn;
	}
	@Test
	public void Welcome() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	}
}

