package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.HomePage;
import pageObjects.RegisterPage;
import pageObjects.Registerpage2;
import pageObjects.Registerpage3;

public class TC001_AccountRegisration extends BaseClass {

	@Test
	public void verifyregister() {
		logger.info("***STARTING ACCOUNT REGISTER TEST***");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickRegisterLink();

			RegisterPage rp = new RegisterPage(driver);
			rp.setEmail(pt.getProperty("Remail"));
			rp.clickcontine();

			Registerpage2 rp2 = new Registerpage2(driver);
			rp2.clickProceedToCrete();

			Registerpage3 rp3 = new Registerpage3(driver);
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
