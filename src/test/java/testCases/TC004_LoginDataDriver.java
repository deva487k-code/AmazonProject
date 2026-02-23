package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoggedPage;
import pageObjects.RegisterPage;
import pageObjects.SingInStep2;
import utilities.DataProviders;

public class TC004_LoginDataDriver extends BaseClass {

	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class)
	public void verify_loginDDT(String email, String password, String exp) {

		logger.info("***STARTING LOGIN DDT TEST***");
		logger.info("Email: " + email + " | Expected: " + exp);

		try {
			HomePage hp = new HomePage(driver);
			hp.clickRegisterLink();

			RegisterPage rp = new RegisterPage(driver);
			rp.setEmail(email);

			RegisterPage.NextPage flow = rp.submitEmail();

			if (flow == RegisterPage.NextPage.PASSWORD_PAGE) {

				SingInStep2 si = new SingInStep2(driver);
				si.login(password);

				LoggedPage lp = new LoggedPage(driver);
				boolean isLoggedIn = lp.isMyAccExist();

				if (exp.equalsIgnoreCase("Valid")) {
					Assert.assertTrue(isLoggedIn, "Valid login failed");
					logger.info("Login successful with valid credentials");

					hp.clickSignOut();
					driver.navigate().refresh();

				} else {
					Assert.assertFalse(isLoggedIn, "Invalid login passed");
					logger.info("Invalid login correctly blocked");
					driver.navigate().refresh();
				}

			} else {
				if (exp.equalsIgnoreCase("Invalid")) {
					Assert.assertTrue(true, "Invalid email handled correctly");
					logger.info("Invalid email correctly rejected");
					driver.navigate().refresh();
				} else {
					Assert.fail("Valid email did not reach password page (OTP / Block / Captcha)");
					driver.navigate().refresh();
				}
			}

		} catch (Exception e) {
			logger.error("Test failed due to exception ", e);
			Assert.fail("Exception occurred: " + e.getMessage());
		}

		logger.info("***END LOGIN DDT TEST***");
	}
}