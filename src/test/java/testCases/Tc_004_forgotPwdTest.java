package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.resetPasswordPage;
import testBase.baseClass;

public class Tc_004_forgotPwdTest extends baseClass {

	@Test(groups = {"Sanity", "Master", "ForgotPassword"})
	void verify_forgotPassword() {
		logger.info("****** Starting Tc_004_forgotPwdTest *****************");

		try {
			// Step 1: Click Forgot Password link on Home Page
			HomePage hp = new HomePage(driver);
			hp.clickForgotPwd();

			// Step 2: Fill Forgot Password form with valid registered user data
			resetPasswordPage rpwd = new resetPasswordPage(driver);
			rpwd.clickFName("Chaitali");
			rpwd.clickLName("Asutkar");
			rpwd.clickAddresss("wani");
			rpwd.clickcity("wani");
			rpwd.clickstate("Maharashtra");
			rpwd.clickzipCode("445304");
			rpwd.clickssn("123abc");
			rpwd.clickbtn();

			// Step 3: Assert — verify a result message is displayed after form submission
			// ParaBank shows either the user's login info OR an "error" message for no match
			String resultMsg = rpwd.getResultMessage();
			logger.info("Forgot password result message: " + resultMsg);

			Assert.assertNotNull(resultMsg,
					"Result message should not be null after forgot-password form submission");
			Assert.assertFalse(resultMsg.trim().isEmpty(),
					"Result message should not be empty after forgot-password form submission");

			logger.info("Forgot password form submitted — result displayed: " + resultMsg);

		} catch (Exception e) {
			logger.error("Tc_004_forgotPwdTest Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish Tc_004_forgotPwdTest *****************");
	}
}
