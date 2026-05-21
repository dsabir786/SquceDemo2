package ActionDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Base.BaseClase;

public class ActionDriver {

	private WebDriver driver;
	private WebDriverWait wait;
	
	public ActionDriver(WebDriver driver) {
		this.driver =driver;
		int explicitWait=Integer.parseInt(BaseClase.getpro().getProperty("explicitWait"));
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
	}
	public void Click(By by) {
		waitforElementToBeClickable(by);
		driver.findElement(by).click();
	}
	
	public void enterText(By by,String value) {
		waitforElementToBeVisible(by);
		driver.findElement(by).clear();
		driver.findElement(by).sendKeys(value);
	}
	public String getText(By by) {
		waitforElementToBeVisible(by);
		return driver.findElement(by).getText();
	}
	public void compareText(By by,String expectedText) {
		waitforElementToBeVisible(by);
		String actuaText =driver.findElement(by).getText();
		if(expectedText.equals(actuaText)) {
			System.out.println("Texts are matching:-"+actuaText+"not equals"+expectedText);
		}
		else {
			System.out.println("Texts are not matching:-"+actuaText+"not equals"+expectedText);

		}
	}
	
	public boolean isDisplayed(By by) {
		waitforElementToBeVisible(by);
		boolean isDisplayed =driver.findElement(by).isDisplayed();
		if(isDisplayed) {
			System.out.println("element is visible");
			return isDisplayed;
		}
		else {
			return isDisplayed;
		}
	}
	
	public void waitforPageLoad(int timesOutInSec) {
		wait.withTimeout(Duration.ofSeconds(timesOutInSec)).until(WebDriver ->((JavascriptExecutor)WebDriver)
				.executeScript("retrun document.readystate").equals("complete"));
	}
	
	public void ScrollToElement(By by) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement element = driver.findElement(by);
		js.executeScript("arguments[0], scrollInToView(true)",element);
	}
	
	private void waitforElementToBeClickable(By by) {
		wait.until(ExpectedConditions.elementToBeClickable(by));
	}
	
	private void waitforElementToBeVisible(By by) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(by));
	}
}
