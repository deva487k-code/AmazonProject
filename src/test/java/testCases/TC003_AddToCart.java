
package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.HomePage;
import pageObjects.RegisterPage;
import pageObjects.SearchSeleniumbook2;
import pageObjects.SearchedPage;
import pageObjects.SingInStep2;

public class TC003_AddToCart extends BaseClass {

	@Test
	public void AddToCart() {
		logger.info("***STARTING ADD TO CART TEST***");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickRegisterLink();

			RegisterPage rp = new RegisterPage(driver);
			rp.setEmail(pt.getProperty("email"));
			rp.clickcontine();
			Thread.sleep(5000);

			SingInStep2 si = new SingInStep2(driver);
			si.setpassword(pt.getProperty("password"));
			si.clickSignin();
			Thread.sleep(5000);
			// HomePage
			hp.enterSearchText("selenium with java");

			SearchedPage sp = new SearchedPage(driver);
			sp.Clickjavawithsele();
			sp.SwitchToNewWindow(); // Switch to newly opened window

			SearchSeleniumbook2 ssb = new SearchSeleniumbook2(driver);
			ssb.clickAddToCart();

			Assert.assertTrue(ssb.isCartConfirmationDisplayed());

		} catch (Exception e) {
			logger.error("Test failed due to exception ", e);
			Assert.fail("Exception occurred: " + e.getMessage());
		}
		logger.info("***END ADD TO CART TEST***");

	}

}
