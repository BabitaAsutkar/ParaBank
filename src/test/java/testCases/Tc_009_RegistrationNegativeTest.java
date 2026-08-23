package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.baseClass;

/**
 * TC_009: Registration Negative Tests
 * Covers: empty form, duplicate username, password mismatch.
 */
public class Tc_009_RegistrationNegativeTest extends baseClass {

	/**
	 * TC_009a: Submit registration form with ALL fields empty.
	 * Expected: Registration should NOT succeed.
	 */
	@Test(priority = 1, groups = {"Regression", "Master", "Registration"})
	void verify_Registration_EmptyForm() {
		logger.info("****** Starting TC_009a: Empty Form Registration *****************");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickregister();

			AccountRegistrationPage regPage = new AccountRegistrationPage(driver);
			// Click Register without filling any field
			regPage.ClickRegister();

			String confirmMsg = regPage.getConfirMessage();
			logger.info("TC_009a result message: " + confirmMsg);

			Assert.assertNotEquals(confirmMsg,
					"Your account was created successfully. You are now logged in.",
					"NEGATIVE TEST FAILED: Registration should NOT succeed with an empty form");

			logger.info("TC_009a PASSED: Empty form correctly rejected");

		} catch (Exception e) {
			logger.error("TC_009a Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_009a *****************");
	}

	/**
	 * TC_009b: Register with a username that already exists.
	 * Expected: Application shows a duplicate/conflict error.
	 */
	@Test(priority = 2, groups = {"Regression", "Master", "Registration"})
	void verify_Registration_DuplicateUsername() {
		logger.info("****** Starting TC_009b: Duplicate Username *****************");
		try {
			String existingUsername = p.getProperty("username");

			HomePage hp = new HomePage(driver);
			hp.clickregister();

			AccountRegistrationPage regPage = new AccountRegistrationPage(driver);
			regPage.ClickFirstName(randomString().toUpperCase());
			regPage.ClickLastName(randomString().toUpperCase());
			regPage.ClickAddress(randomAddress().toUpperCase());
			regPage.ClickAddressCity(randomCity().toUpperCase());
			regPage.ClickState(randomState().toUpperCase());
			regPage.ClickZipCode(randomZipCode());
			regPage.ClickPhoneNo(randomNumber());
			regPage.ClickSSN(randomSSN());
			regPage.ClickUserName(existingUsername); // duplicate username from config
			String pwd = randomAlphaNumeric();
			regPage.ClickPassword(pwd);
			regPage.ClickRepeatedPassword(pwd);
			regPage.ClickRegister();

			String msg = regPage.getConfirMessage();
			logger.info("TC_009b result message: " + msg);

			// Should NOT see the success message
			Assert.assertNotEquals(msg,
					"Your account was created successfully. You are now logged in.",
					"NEGATIVE TEST FAILED: Duplicate username '" + existingUsername + "' should be rejected");

			// Verify the error is about username conflict
			boolean hasErrorMsg = (msg != null) && (
					msg.toLowerCase().contains("already") ||
					msg.toLowerCase().contains("exists") ||
					msg.toLowerCase().contains("taken") ||
					msg.toLowerCase().contains("error")
			);
			Assert.assertTrue(hasErrorMsg,
					"Expected duplicate username error but got: " + msg);

			logger.info("TC_009b PASSED: Duplicate username correctly rejected");

		} catch (Exception e) {
			logger.error("TC_009b Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_009b *****************");
	}

	/**
	 * TC_009c: Register with mismatched Password and Confirm Password.
	 * Expected: Application rejects with a password mismatch error.
	 */
	@Test(priority = 3, groups = {"Regression", "Master", "Registration"})
	void verify_Registration_PasswordMismatch() {
		logger.info("****** Starting TC_009c: Password Mismatch *****************");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickregister();

			AccountRegistrationPage regPage = new AccountRegistrationPage(driver);
			regPage.ClickFirstName(randomString().toUpperCase());
			regPage.ClickLastName(randomString().toUpperCase());
			regPage.ClickAddress(randomAddress().toUpperCase());
			regPage.ClickAddressCity(randomCity().toUpperCase());
			regPage.ClickState(randomState().toUpperCase());
			regPage.ClickZipCode(randomZipCode());
			regPage.ClickPhoneNo(randomNumber());
			regPage.ClickSSN(randomSSN());
			regPage.ClickUserName(randomString().toUpperCase());
			regPage.ClickPassword("Password123@");
			regPage.ClickRepeatedPassword("DifferentPass99@"); // intentional mismatch
			regPage.ClickRegister();

			String msg = regPage.getConfirMessage();
			logger.info("TC_009c result message: " + msg);

			Assert.assertNotEquals(msg,
					"Your account was created successfully. You are now logged in.",
					"NEGATIVE TEST FAILED: Password mismatch should prevent registration");

			logger.info("TC_009c PASSED: Password mismatch correctly blocked registration");

		} catch (Exception e) {
			logger.error("TC_009c Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_009c *****************");
	}
}
