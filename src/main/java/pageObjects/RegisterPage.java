package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class RegisterPage extends BasePage {
	public RegisterPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//input[@id='ap_email_login']")
	WebElement emailTxt;
	@FindBy(xpath = "//*[@id=\"continue\"]/span/input")
	WebElement continueBtn;
	@FindBy(id = "ap_password")
	WebElement passwordTxt;
	@FindBy(xpath = "//div[contains(@class,'a-alert-content') and contains(text(),'Enter your mobile number')]")
	WebElement invalidAlert;

	public enum NextPage {
		PASSWORD_PAGE, SAME_PAGE
	}

	public void setEmail(String email) {
		type(emailTxt, email);
	}

	public void clickcontine() {
		click(continueBtn);
	}

	public NextPage submitEmail() {
		click(continueBtn);

		if (isVisible(passwordTxt, 5)) { // 5 is time
			return NextPage.PASSWORD_PAGE;
		} else {
			return NextPage.SAME_PAGE;
		}
	}
	
	public boolean isInvalidAlertPresent() {
		return isDisplayed(invalidAlert);
	}

}