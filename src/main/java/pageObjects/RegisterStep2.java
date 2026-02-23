package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BaseClass;
import base.BasePage;

public class RegisterStep2 extends BasePage {

	@FindBy(xpath = "//*[@id=\"intention-submit-button\"]/span/input")
	WebElement clkregister;

	public RegisterStep2(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
	}

	public void clickProceedToCrete() {
		click(clkregister);
	}

}