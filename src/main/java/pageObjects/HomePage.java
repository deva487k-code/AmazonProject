package pageObjects;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//div[@id=\"nav-link-accountList\"]//a[1]")
	WebElement registerlink;
	@FindBy(xpath = "//*[@id=\"twotabsearchtextbox\"]")
	WebElement searchTextBox;
	@FindBy(id = "nav-link-accountList")
	WebElement accountAndLists;
	@FindBy(xpath = "//span[normalize-space()=\"Sign Out\"]")
	WebElement signout;

	public void clickRegisterLink() {
		registerlink.click();
	}

	public void enterSearchText(String sear) {
		searchTextBox.sendKeys(sear);
		searchTextBox.sendKeys(Keys.ENTER);
	}
	
	public void clickSignOut() {
		Actions act = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		act.moveToElement(accountAndLists).perform();

		wait.until(ExpectedConditions.visibilityOf(signout));
		wait.until(ExpectedConditions.elementToBeClickable(signout)).click();;

		//signout.click();
	}
	
	public void clickSignOutSafe() {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        wait.until(ExpectedConditions.elementToBeClickable(signout)).click();
	    } catch (Exception e) {
	        System.out.println("Logout skipped due to session/state issue");
	    }
	}
	
	
	
}
