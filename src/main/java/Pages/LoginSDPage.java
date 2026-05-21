package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import ActionDriver.ActionDriver;

public class LoginSDPage {

	private ActionDriver actionDriver;
	
	private By userN = By.id("user-name");
	private By Pwsd = By.id("password");
	private By logBt = By.id("login-button");
	
	public LoginSDPage(WebDriver driver) {
		this.actionDriver = new ActionDriver(driver);
	}
	public void SdLogin(String username, String pasword) {
		actionDriver.enterText(userN, username);
		actionDriver.enterText(Pwsd, pasword);
		actionDriver.Click(logBt);
	}
}
