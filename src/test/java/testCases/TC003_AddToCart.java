
package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoggedPage;
import pageObjects.RegisterPage;
import pageObjects.SearchSeleniumbook2;
import pageObjects.SearchedPage;
import pageObjects.SingInPage2;

public class TC003_AddToCart extends BaseClass {

	@Test
	public void AddToCart() {
		try {
			HomePage hp = new HomePage(driver);
			hp.clickRegisterLink();

			RegisterPage rp = new RegisterPage(driver);
			rp.setemail(pt.getProperty("email"));
			rp.clickcontine();
			Thread.sleep(5000);

			SingInPage2 si = new SingInPage2(driver);
			si.setpassword(pt.getProperty("password"));
			si.clickSignin();
			
			//HomePage 
			hp.enterSearchText("selenium with java");

			SearchedPage sp = new SearchedPage(driver);
			sp.Clickjavawithsele();
			sp.SwitchToNewWindow(); // Switch to newly opened window

			SearchSeleniumbook2 ssb = new SearchSeleniumbook2(driver);
			ssb.clickAddToCart();

			Assert.assertTrue(ssb.isCartConfirmationDisplayed());

		} catch (Exception e) {
			logger.error("test failed", e);
			logger.debug("debug logs");
			Assert.fail();
		}

	}

}
