package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BaseClass;
import base.BasePage;

public class Registerpage2 extends BasePage {

	@FindBy(xpath = "//*[@id=\"intention-submit-button\"]/span/input")
	WebElement clkregister;

	public Registerpage2(WebDriver driver) {
		// TODO Auto-generated constructor stub
		super(driver);
	}

	public void clickProceedToCrete() {
		clkregister.click();
	}

}
