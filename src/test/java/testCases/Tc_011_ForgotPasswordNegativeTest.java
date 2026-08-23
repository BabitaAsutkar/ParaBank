package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.resetPasswordPage;
import testBase.baseClass;

/**
 * TC_011: Forgot Password — Negative and Assertion Tests.
 * Covers: empty form submission, non-existent user, verifying result message is shown.
 */
public class Tc_011_ForgotPasswordNegativeTest extends baseClass {

	/**
	 * TC_011a: Submit Forgot Password form with ALL fields empty.
	 * Expected: Validation errors shown — form should NOT submit and return credentials.
	 */
	@Test(priority = 1, groups = {"Regression", "Master", "ForgotPassword"})
	void verify_ForgotPassword_EmptyForm() {
		logger.info("****** Starting TC_011a: Forgot Password Empty Form *****************");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickForgotPwd();

			resetPasswordPage rpwd = new resetPasswordPage(driver);
			// Submit without filling any field
			rpwd.clickbtn();

			String msg = rpwd.getResultMessage();
			logger.info("TC_011a result: " + msg);

			// Either validation errors appear or an error message — should NOT return credentials
			// Success would show a username/password — we check it does NOT contain login info
			boolean containsCredentials = (msg != null) && (
					msg.toLowerCase().contains("your username is") ||
					msg.toLowerCase().contains("your password has been sent")
			);
			Assert.assertFalse(containsCredentials,
					"NEGATIVE TEST FAILED: Empty forgot-password form should NOT return credentials. Got: " + msg);

			logger.info("TC_011a PASSED: Empty form correctly handled (no credentials returned)");

		} catch (Exception e) {
			logger.error("TC_011a Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_011a *****************");
	}

	/**
	 * TC_011b: Submit Forgot Password with data that does NOT match any registered user.
	 * Expected: Application shows "Customer Lookup Error" or "no results" — NOT credentials.
	 */
	@Test(priority = 2, groups = {"Regression", "Master", "ForgotPassword"})
	void verify_ForgotPassword_NonExistentUser() {
		logger.info("****** Starting TC_011b: Forgot Password Non-Existent User *****************");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickForgotPwd();

			resetPasswordPage rpwd = new resetPasswordPage(driver);
			rpwd.clickFName("ZZZZNONEXISTENT");
			rpwd.clickLName("ZZZZFAKEUSER");
			rpwd.clickAddresss("999 Nowhere Street");
			rpwd.clickcity("FakeCity");
			rpwd.clickstate("ZZ");
			rpwd.clickzipCode("00000");
			rpwd.clickssn("000-000-000");
			rpwd.clickbtn();

			String msg = rpwd.getResultMessage();
			logger.info("TC_011b result: " + msg);

			// Result must exist (some response was shown)
			Assert.assertNotNull(msg,
					"FAILED: A result message must be displayed after form submission");
			Assert.assertFalse(msg.trim().isEmpty(),
					"FAILED: Result message must not be empty");

			// Verify it is an error — NOT actual credentials being returned
			boolean isError = msg.toLowerCase().contains("error") ||
					msg.toLowerCase().contains("no result") ||
					msg.toLowerCase().contains("not found") ||
					msg.toLowerCase().contains("lookup") ||
					msg.toLowerCase().contains("could not");
			Assert.assertTrue(isError,
					"Expected a 'Customer Lookup Error' type message for non-existent user, but got: " + msg);

			logger.info("TC_011b PASSED: Non-existent user lookup correctly returns error message");

		} catch (Exception e) {
			logger.error("TC_011b Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_011b *****************");
	}

	/**
	 * TC_011c: Submit Forgot Password with VALID registered user data.
	 * Expected: Application shows a success result with the user's info.
	 * This validates TC_004 now has a proper assertion.
	 */
	@Test(priority = 3, groups = {"Sanity", "Master", "ForgotPassword"})
	void verify_ForgotPassword_ValidUser_HasResult() {
		logger.info("****** Starting TC_011c: Forgot Password Valid User Result *****************");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickForgotPwd();

			resetPasswordPage rpwd = new resetPasswordPage(driver);
			rpwd.clickFName("Chaitali");
			rpwd.clickLName("Asutkar");
			rpwd.clickAddresss("wani");
			rpwd.clickcity("wani");
			rpwd.clickstate("Maharashtra");
			rpwd.clickzipCode("445304");
			rpwd.clickssn("123abc");
			rpwd.clickbtn();

			// Key assertion — MUST have a result message (was missing in original TC_004)
			String resultMsg = rpwd.getResultMessage();
			logger.info("TC_011c result: " + resultMsg);

			Assert.assertNotNull(resultMsg,
					"FAILED: Result message must NOT be null after forgot-password form submission");
			Assert.assertFalse(resultMsg.trim().isEmpty(),
					"FAILED: Result message must NOT be empty after form submission");

			logger.info("TC_011c PASSED: Forgot password form shows a result: " + resultMsg);

		} catch (Exception e) {
			logger.error("TC_011c Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_011c *****************");
	}
}
