package pageObjects;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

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
	

	public void clickRegisterLink() {
		registerlink.click();
	}
	public void enterSearchText(String sear) {
		searchTextBox.sendKeys(sear);
		searchTextBox.sendKeys(Keys.ENTER);
	}

	
	
}
