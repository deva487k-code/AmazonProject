package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.HomePage;
import pageObjects.RegisterPage;
import pageObjects.RegisterStep2;
import pageObjects.RegisterStep3;

public class TC001_AccountRegistration extends BaseClass {

	@Test
	public void verifyregister() {
		logger.info("***STARTING ACCOUNT REGISTER TEST***");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickRegisterLink();

			RegisterPage rp = new RegisterPage(driver);
			rp.setEmail(pt.getProperty("Remail"));
			rp.clickcontine();

			RegisterStep2 rp2 = new RegisterStep2(driver);
			rp2.clickProceedToCrete();

			RegisterStep3 rp3 = new RegisterStep3(driver);
			rp3.setPhoneNumber(pt.getProperty("phone"));
			rp3.setName("deva");
			rp3.setPassword(pt.getProperty("Rpassword"));
			rp3.clickContinu();

		} catch (Exception e) {
			logger.error("Test failed due to exception ", e);
			Assert.fail("Exception occurred: " + e.getMessage());
		}
		logger.info("***END ACCOUNT REGISTER TEST***");
	}

}
