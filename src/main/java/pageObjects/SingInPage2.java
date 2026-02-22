package pageObjects;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class SingInPage2 extends BasePage {

	public SingInPage2(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//*[@id=\"ap_password\"]")
	WebElement password;

	@FindBy(xpath = "//*[@id=\"signInSubmit\"]")
	WebElement clicksignin;
	

	public void setpassword(String pass) {
		password.sendKeys(pass);
	}

	public void clickSignin() {
		clicksignin.click();
	}

	public void login(String pwd) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
	    wait.until(ExpectedConditions.visibilityOf(password));
	    password.sendKeys(pwd);
	    clicksignin.click();
	}
	
	}
