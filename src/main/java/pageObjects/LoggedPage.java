package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class LoggedPage extends BasePage {

	public LoggedPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//*[@id=\"nav-link-accountList-nav-line-1\"]")
	WebElement textdeva;

	public String getTextdeva() {
		try {
			return textdeva.getText();
		} catch (Exception e) {
			return e.getMessage();
		}
	}

	public boolean isMyAccExist() {
		try {
			return textdeva.isDisplayed();
		} catch (Exception e) {
			return false;
		}

	}

}
