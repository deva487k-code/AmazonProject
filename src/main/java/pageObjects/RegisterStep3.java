package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class RegisterStep3 extends BasePage {

	public RegisterStep3(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//input[@id=\"ap_phone_number\"]")
	WebElement setnumber;
	@FindBy(xpath = "//input[@id=\"ap_customer_name\"]")
	WebElement setname;
	@FindBy(xpath = "//input[@id=\"ap_password\"]")
	WebElement password;
	@FindBy(xpath = "//input[@id=\"continue\"]")
	WebElement btncontine;

	public void setPhoneNumber(String phone) {
		type(setnumber,phone);
	}

	public void setName(String name) {
		type(setname,name);
	}

	public void setPassword(String pwn) {
		type(password,pwn);
	}

	public void clickContinu() {
		click(btncontine);
	}

}
