package testNG;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestScript1 extends BaseClass {
	@Test
	
	public void ClickOnBooks() {
		driver.findElement(By.partialLinkText("Books")).click();
		Reporter.log("Books Page is Displayed",true);
	}
}
