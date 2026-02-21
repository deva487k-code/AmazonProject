package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class RegisterPage extends BasePage {
	public RegisterPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//input[@id='ap_email_login']")
	WebElement emailtxt;
	@FindBy(xpath = "//*[@id=\"continue\"]/span/input")
	WebElement clkcontine;

	public void setemail(String email) {
		emailtxt.sendKeys(email);
	}

	public void clickcontine() {
		clkcontine.click();
	}
}
