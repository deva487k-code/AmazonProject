package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class PasswordAssistanceForgetPassword extends BasePage {

	public PasswordAssistanceForgetPassword(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath = "//input[@id=\"continue\"]")
	WebElement clkcontineToForgetpassword;
	
	public void clickContineOnPassword() {
		click(clkcontineToForgetpassword);
	}

}
