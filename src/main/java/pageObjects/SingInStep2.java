package pageObjects;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class SingInStep2 extends BasePage {

	public SingInStep2(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//*[@id=\"ap_password\"]")
	WebElement password;

	@FindBy(xpath = "//*[@id=\"signInSubmit\"]")
	WebElement clicksignin;
	
	@FindBy(xpath = "//a[@id=\"auth-fpp-link-bottom\"]")
	WebElement forgetpwnlink;

	public void setpassword(String pass) {
		type(password, pass);
	}

	public void clickSignin() {
		click(clicksignin);
	}

	public void login(String pwd) {
		type(password, pwd);
		click(clicksignin);
	}
	
	public void clickForgetPasswordLink() {
		click(forgetpwnlink);
	}

}
