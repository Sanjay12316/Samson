package pageOfModel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class LoginPage{
	//declaration
	@FindBy(id = "Email")
	private WebElement emailfield;
	
	@FindBy(id = "Password")
	private WebElement passwordfield;
	
	@FindBy(xpath = "//input[@value='Log in']")
	private WebElement loginbutton;
	
	//initialization
    public LoginPage(WebDriver driver) {
    	PageFactory.initElements(driver, this);
    }
    //calling getter method
	public WebElement getEmailfield() {
		return emailfield;
	}

	public WebElement getPasswordfield() {
		return passwordfield;
	}

	public WebElement getLoginbutton() {
		return loginbutton;
	}

    @Test
    
    public void register() {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://demowebshop.tricentis.com/login");
	WelcomePage wp = new WelcomePage(driver);
	wp.getReglink().click();

	LoginPage lp = new LoginPage(driver);
	lp.getEmailfield().sendKeys("sanjay123@gmil.com");
	lp.getPasswordfield().sendKeys("Passwords@123");
	lp.getLoginbutton().click();
    }	
}