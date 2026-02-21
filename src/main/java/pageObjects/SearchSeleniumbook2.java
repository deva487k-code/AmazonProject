package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BaseClass;
import base.BasePage;

public class SearchSeleniumbook2 extends BasePage {

	public SearchSeleniumbook2(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//*[@id=\"add-to-cart-button\"]")
	WebElement addtocartbtn;
	@FindBy(xpath = "//div[@class=\"nav-ewc-content\"]//ul//li[1]")
	WebElement addtocartbnt2;

	public void clickAddToCart() {
		addtocartbtn.click();
	}

	public boolean isCartConfirmationDisplayed() {

		return addtocartbnt2.isDisplayed();
	}

}
