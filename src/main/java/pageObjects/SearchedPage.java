package pageObjects;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class SearchedPage extends BasePage {

	public SearchedPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//span[contains(text(),\"Selenium with Java – A Beginner’s Guide\")]")
	WebElement dynamic;

	public void Clickjavawithsele() {
		click(dynamic);
	}

	public void SwitchToNewWindow() {
		//switchToNewWindow();
		System.out.println(driver.getTitle());                //Amazon.in : selenium with java
		switchToWindowByTitle("Selenium with Java – A Beginner’s Guide : Pallavi Sharma: Amazon.in: Books");
		System.out.println(driver.getTitle());                //Selenium with Java – A Beginner’s Guide : Pallavi Sharma: Amazon.in: Books
	}
}
