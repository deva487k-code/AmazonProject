package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class VerifyCodeForForgetPWD extends BasePage {

	public VerifyCodeForForgetPWD(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath = "//span[@class='a-size-base transaction-approval-word-break']")
	WebElement isVerifyMsgDisplayed;
	
	public boolean isVerifyMSGDisplay() {
		return isDisplayed(isVerifyMsgDisplayed);
	}
	
	
	
}
