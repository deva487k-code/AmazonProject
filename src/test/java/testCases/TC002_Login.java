package testCases;

import org.apache.logging.log4j.Marker;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoggedPage;
import pageObjects.PasswordAssistanceForgetPassword;
import pageObjects.RegisterPage;
import pageObjects.RegisterStep2;
import pageObjects.SingInStep2;
import pageObjects.VerifyCodeForForgetPWD;

public class TC002_Login extends BaseClass {

	HomePage hp;
	RegisterPage rp;
	SingInStep2 si2;
	LoggedPage lp;
	PasswordAssistanceForgetPassword pafp;
	VerifyCodeForForgetPWD vc;

	@BeforeMethod
	public void setupPage() {
		hp = new HomePage(driver);
		rp = new RegisterPage(driver);
		si2 = new SingInStep2(driver);
		lp = new LoggedPage(driver);
		pafp = new PasswordAssistanceForgetPassword(driver);
		vc = new VerifyCodeForForgetPWD(driver);
	}

	@Test(priority = 1, enabled = false)

	public void VerifyLoginTest() throws InterruptedException {
		logger.info("***STARTING LOGIN TEST***");
		try {
			hp.clickRegisterLink();

			rp.setEmail(pt.getProperty("email"));
			rp.clickcontine();
			Thread.sleep(5000);

			si2.setpassword(pt.getProperty("password"));
			si2.clickSignin();

			String actualtext = lp.getTextdeva();

			Assert.assertTrue(actualtext.contains("Devakumar"), "greeting msg not display");

		} catch (Exception e) {
			logger.error("Test failed due to exception ", e);
			Assert.fail("Exception occurred: " + e.getMessage());
		}
		logger.info("***END LOGIN TEST***");
	}

	@Test(priority = 2, enabled = false)
	public void LoginWithBlankFields() {
		logger.info("***STARTING LOGIN WITH BLANK FIELDS***");
		try {

			hp.clickRegisterLink();

			rp.clickcontine();

			Assert.assertTrue(rp.isInvalidAlertPresent(), "Alert msg not Appearing ");

		} catch (Exception e) {
			logger.error("Test failed due to exception ", e);
			Assert.fail("Exception occurred: " + e.getMessage());
		}
		logger.info("***END LOGIN WITH BLANK FIELDS***");

	}

	@Test(priority = 3,enabled = false)
	public void VerifyForgetPasswordFunc() {
		logger.info("***STARTING VERIFY FORGET PASSWORD FUNCTIONALITY***");
		try {

			hp.clickRegisterLink();

			rp.setEmail(pt.getProperty("email"));
			rp.clickcontine();
			Thread.sleep(5000);

			si2.clickForgetPasswordLink();

			pafp.clickContineOnPassword();

			Assert.assertTrue(vc.isVerifyMSGDisplay(), "Alert msg not Appearing ");

		} catch (Exception e) {
			logger.error("Test failed due to exception ", e);
			Assert.fail("Exception occurred: " + e.getMessage());
		}
		logger.info("***END VERIFY FORGET PASSWORD FUNCTIONALITY***");

	}
	
	@Test(priority = 4)
	public void VerifyLoginWithValidPhoneNumber() throws InterruptedException {
		logger.info("***STARTING LOGIN WITH VALID PHONE NUMBER TEST***");
		try {
			hp.clickRegisterLink();

			rp.setEmail(pt.getProperty("phone"));
			rp.clickcontine();
			//Thread.sleep(5000);

			si2.setpassword(pt.getProperty("password"));
			si2.clickSignin();

			String actualtext = lp.getTextdeva();

			Assert.assertTrue(actualtext.contains("Devakumar"), "greeting msg not display");

		} catch (Exception e) {
			logger.error("Test failed due to exception ", e);
			Assert.fail("Exception occurred: " + e.getMessage());
		}
		logger.info("***END LOGIN WITH VALID PHONE NUMBER TEST***");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
