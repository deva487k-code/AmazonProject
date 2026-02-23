package base;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

	protected WebDriver driver;
	protected WebDriverWait wait;

	public BasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	protected void hover(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
		new Actions(driver).moveToElement(element).perform();
	}

	protected void click(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}

	protected void type(WebElement element, String value) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(value);
	}

	protected boolean isDisplayed(WebElement element) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			return element.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	protected String getText(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
		return element.getText();
	}

	protected void jsClick(WebElement element) {
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}

	protected boolean isVisible(WebElement element, int seconds) {
		try {
			new WebDriverWait(driver, Duration.ofSeconds(seconds)).until(ExpectedConditions.visibilityOf(element));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	protected void pressKey(WebElement element, Keys key) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.sendKeys(key);
	}

	protected void refreshPage() {
		driver.navigate().refresh();
	}

	protected void back() {
		driver.navigate().back();
	}

	protected void acceptAlert() {
		wait.until(ExpectedConditions.alertIsPresent());
		driver.switchTo().alert().accept();
	}

	protected void dismissAlert() {
		wait.until(ExpectedConditions.alertIsPresent());
		driver.switchTo().alert().dismiss();
	}

	protected void switchToFrame(WebElement frameElement) {
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(frameElement));
	}

	// window handle
	protected void switchToNewWindow() {
		String parent = driver.getWindowHandle();
		for (String win : driver.getWindowHandles()) {
			if (!win.equals(parent)) {
				driver.switchTo().window(win);
				return;
			}
		}
	}

	protected void switchToWindowByTitle(String expectedTitle) {
		for (String window : driver.getWindowHandles()) {
			driver.switchTo().window(window);
			if (driver.getTitle().contains(expectedTitle)) {
				return;
			}
		}
	}
}
