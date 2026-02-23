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
	@FindBy(id = "nav-link-accountList")
	WebElement accountAndLists;
	@FindBy(xpath = "//span[normalize-space()=\"Sign Out\"]")
	WebElement signout;
	@FindBy(xpath = "//a[@id=\"nav-cart\"]")
	WebElement cartIcon;
	@FindBy(xpath = "//a[@id=\"nav-logo-sprites\"]")
	WebElement logo;

	public void clickRegisterLink() {
		click(registerlink);
	}

	public void enterSearchText(String value) {
		type(searchTextBox, value);
		pressKey(searchTextBox, Keys.ENTER);
	}

	public boolean isDisplaySearchBox() {
		return isDisplayed(searchTextBox);
	}

	public void clickSignOut() {
		hover(accountAndLists); // hover
		click(signout); // then click
	}
	public boolean isCartIconDisplayed() {
	    return isDisplayed(cartIcon);   // BasePage utility
	}
	public boolean isAmazonlogoDisplayed() {
		return isDisplayed(logo);
	}

}