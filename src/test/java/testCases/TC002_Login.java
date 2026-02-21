package testCases;

import org.apache.logging.log4j.Marker;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pageObjects.HomePage;
import pageObjects.LoggedPage;
import pageObjects.RegisterPage;
import pageObjects.SingInPage2;

public class TC002_Login extends BaseClass {
	@Test
	public void VerifyLoginTest() throws InterruptedException {
		try {
			HomePage hp = new HomePage(driver);
			hp.clickRegisterLink();

			RegisterPage rp = new RegisterPage(driver);
			rp.setemail(pt.getProperty("email"));
			rp.clickcontine();
			Thread.sleep(10000);

			SingInPage2 si = new SingInPage2(driver);
			si.setpassword(pt.getProperty("password"));
			si.clickSignin();

			LoggedPage lp = new LoggedPage(driver);
			String actualtext = lp.getTextdeva();

			Assert.assertTrue(actualtext.contains("Devakumar"), "greeting msg not display");

		} catch (Exception e) {
			logger.error("test failed", e);
			logger.debug("Debug logs");
			Assert.fail();
		}

	}
}
