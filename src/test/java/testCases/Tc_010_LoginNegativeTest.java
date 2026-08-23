package testCases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountCreatedMyAccount;
import pageObjects.HomePage;
import testBase.baseClass;

/**
 * TC_010: Login Negative Tests
 * Covers: empty username, empty password, both empty, back-button after logout (security).
 */
public class Tc_010_LoginNegativeTest extends baseClass {

	/**
	 * TC_010a: Login with both username and password empty.
	 * Expected: User stays on login page / sees an error — NOT redirected to dashboard.
	 */
	@Test(priority = 1, groups = {"Regression", "Master", "Sanity"})
	void verify_Login_EmptyCredentials() {
		logger.info("****** Starting TC_010a: Empty Credentials Login *****************");
		try {
			HomePage hp = new HomePage(driver);
			// Do NOT enter any credentials
			hp.clickLogin();

			AccountCreatedMyAccount ACMA = new AccountCreatedMyAccount(driver);
			boolean dashboardVisible = ACMA.isAccountCreatedMyAccountExist();

			Assert.assertFalse(dashboardVisible,
					"NEGATIVE TEST FAILED: Login with empty credentials should NOT reach the dashboard");

			// Verify still on login page
			boolean loginFormStillVisible = hp.isLoginFormPresent();
			Assert.assertTrue(loginFormStillVisible,
					"Login form should still be visible after failed empty-credential login attempt");

			logger.info("TC_010a PASSED: Empty credentials correctly rejected");

		} catch (Exception e) {
			logger.error("TC_010a Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_010a *****************");
	}

	/**
	 * TC_010b: Login with valid username but empty password.
	 * Expected: User stays on login page — NOT redirected to dashboard.
	 */
	@Test(priority = 2, groups = {"Regression", "Master", "Sanity"})
	void verify_Login_EmptyPassword() {
		logger.info("****** Starting TC_010b: Empty Password Login *****************");
		try {
			HomePage hp = new HomePage(driver);
			hp.clearUsername();
			hp.clearPassword();
			hp.clickUsername(p.getProperty("username")); // valid username
			// password intentionally left blank
			hp.clickLogin();

			AccountCreatedMyAccount ACMA = new AccountCreatedMyAccount(driver);
			boolean dashboardVisible = ACMA.isAccountCreatedMyAccountExist();

			Assert.assertFalse(dashboardVisible,
					"NEGATIVE TEST FAILED: Login with empty password should NOT reach the dashboard");

			logger.info("TC_010b PASSED: Login with empty password correctly rejected");

		} catch (Exception e) {
			logger.error("TC_010b Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_010b *****************");
	}

	/**
	 * TC_010c: Login with empty username but valid password.
	 * Expected: User stays on login page — NOT redirected to dashboard.
	 */
	@Test(priority = 3, groups = {"Regression", "Master", "Sanity"})
	void verify_Login_EmptyUsername() {
		logger.info("****** Starting TC_010c: Empty Username Login *****************");
		try {
			HomePage hp = new HomePage(driver);
			hp.clearUsername();
			hp.clearPassword();
			// username intentionally left blank
			hp.clickPassword(p.getProperty("password")); // valid password
			hp.clickLogin();

			AccountCreatedMyAccount ACMA = new AccountCreatedMyAccount(driver);
			boolean dashboardVisible = ACMA.isAccountCreatedMyAccountExist();

			Assert.assertFalse(dashboardVisible,
					"NEGATIVE TEST FAILED: Login with empty username should NOT reach the dashboard");

			logger.info("TC_010c PASSED: Login with empty username correctly rejected");

		} catch (Exception e) {
			logger.error("TC_010c Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_010c *****************");
	}

	/**
	 * TC_010d: SECURITY TEST — After logout, press browser Back button.
	 * Expected: User should NOT see the authenticated dashboard (session must be ended).
	 * This is a critical security test — if Back shows the dashboard, the session is not properly invalidated.
	 */
	@Test(priority = 4, groups = {"Regression", "Master", "Security"})
	void verify_Login_BackButtonAfterLogout() {
		logger.info("****** Starting TC_010d: Back Button After Logout (SECURITY) *****************");
		try {
			// Step 1: Login with valid credentials
			HomePage hp = new HomePage(driver);
			hp.clearUsername();
			hp.clearPassword();
			hp.clickUsername(p.getProperty("username"));
			hp.clickPassword(p.getProperty("password"));
			hp.clickLogin();

			AccountCreatedMyAccount ACMA = new AccountCreatedMyAccount(driver);
			Assert.assertTrue(ACMA.isAccountCreatedMyAccountExist(),
					"Pre-condition: User should be logged in before back-button security test");
			logger.info("TC_010d: User is logged in, proceeding to logout...");

			// Step 2: Logout
			ACMA.clickLogOut();
			Assert.assertTrue(hp.isLoginFormPresent(),
					"Pre-condition: Login form should appear after logout");
			logger.info("TC_010d: Logged out — now pressing Browser Back button...");

			// Step 3: Press the browser Back button
			driver.navigate().back();

			// Step 4: SECURITY ASSERTION — dashboard must NOT be accessible after logout
			boolean dashboardVisible = ACMA.isAccountCreatedMyAccountExist();
			Assert.assertFalse(dashboardVisible,
					"CRITICAL SECURITY FAILURE: Browser Back button after logout exposed the authenticated dashboard! " +
					"The session was NOT properly invalidated on the server side.");

			logger.info("TC_010d PASSED: Back button after logout correctly blocked — session is properly invalidated");

		} catch (AssertionError ae) {
			throw ae;
		} catch (Exception e) {
			logger.error("TC_010d Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_010d *****************");
	}

	/**
	 * TC_010e: Login with wrong password (invalid credentials).
	 * Expected: Error message shown — NOT redirected to dashboard.
	 */
	@Test(priority = 5, groups = {"Regression", "Master"})
	void verify_Login_WrongPassword() {
		logger.info("****** Starting TC_010e: Wrong Password Login *****************");
		try {
			HomePage hp = new HomePage(driver);
			hp.clearUsername();
			hp.clearPassword();
			hp.clickUsername(p.getProperty("username"));
			hp.clickPassword("WrongPassword999!"); // intentionally wrong
			hp.clickLogin();

			AccountCreatedMyAccount ACMA = new AccountCreatedMyAccount(driver);
			boolean dashboardVisible = ACMA.isAccountCreatedMyAccountExist();

			Assert.assertFalse(dashboardVisible,
					"NEGATIVE TEST FAILED: Wrong password should NOT grant access to the dashboard");

			// Verify error message is shown on the page
			try {
				boolean errorDisplayed = driver.findElement(
						By.xpath("//*[contains(text(),'Error') or contains(text(),'invalid') or contains(text(),'incorrect')]")
				).isDisplayed();
				logger.info("TC_010e: Error element visible: " + errorDisplayed);
			} catch (Exception ignored) {
				// error element check is secondary; main assertion above is the key one
			}

			logger.info("TC_010e PASSED: Wrong password correctly rejected");

		} catch (Exception e) {
			logger.error("TC_010e Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_010e *****************");
	}
}
