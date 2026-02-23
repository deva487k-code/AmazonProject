package testCases;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.HomePage;

public class TC005_SmokeTest extends BaseClass {

	HomePage hp;

	@BeforeMethod
	public void setupPage() {
		hp = new HomePage(driver);
	}

	@Test(priority = 1)
	void verifyHomePageLoads() {
		WebDriverWait Wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		Wait.until(ExpectedConditions.titleContains("Amazon"));
		Assert.assertTrue(driver.getTitle().contains("Amazon"));
	}

	@Test(priority = 2)
	void verifySearchBoxVisible() {
		Assert.assertTrue(hp.isDisplaySearchBox(), "Search box is not displayed");
	}

	@Test(priority = 3)
	void verifyCartIconVisible() {
		Assert.assertTrue(hp.isCartIconDisplayed(), "Cart is not displayed");
	}

	@Test(priority = 4)
	void verifyAmazonLogoVisible() {
		Assert.assertTrue(hp.isAmazonlogoDisplayed(), "Amazon Logo is not displayed");
	}

}
