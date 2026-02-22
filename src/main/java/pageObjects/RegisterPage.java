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
	
	    public enum NextPage {
	        PASSWORD_PAGE,
	        SAME_PAGE
	    }

	    public void setEmail(String email) {
	        emailTxt.clear();
	        emailTxt.sendKeys(email);
	    }
	   public void clickcontine() {
		   continueBtn.click();
	   }
	    
	    
	   public NextPage submitEmail() {

		    continueBtn.click();
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    try {
		        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("ap_password")));
		        return NextPage.PASSWORD_PAGE;
		    } catch (Exception e) {
		        return NextPage.SAME_PAGE;
		    }
		}
	}
