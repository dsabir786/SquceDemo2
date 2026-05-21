package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import ActionDriver.ActionDriver;

public class HomeSDPage {
	
	private ActionDriver actionDriver;
	private By item =By.xpath("//div[contains(text(),'Sauce Labs Backpack')]");
	
	
	public HomeSDPage(WebDriver driver) {
		this.actionDriver = new ActionDriver(driver);
	}

	public void HomeSD1() {
		actionDriver.Click(item);
		
	}
}
