package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountCreatedMyAccount;
import pageObjects.HomePage;
import testBase.baseClass;

public class Tc_006_LogOut extends baseClass {

	@Test(groups = {"Regression", "Master", "Sanity"})
	void Verify_LogOut() {
		logger.info("****** Starting Tc_006_LogOut *****************");
		try {
			// Step 1: Login first so we have a session to logout from
			HomePage hp = new HomePage(driver);
			hp.clickUsername(p.getProperty("username"));
			hp.clickPassword(p.getProperty("password"));
			hp.clickLogin();

			AccountCreatedMyAccount ACMA = new AccountCreatedMyAccount(driver);

			// Step 2: Verify we are logged in before attempting logout
			Assert.assertTrue(ACMA.isAccountCreatedMyAccountExist(),
					"Pre-condition failed: User should be logged in before logout test");
			logger.info("User is logged in — proceeding to logout");

			// Step 3: Click Logout
			ACMA.clickLogOut();

			// Step 4: Assert login form is visible again — confirms redirect back to login page
			boolean loginFormVisible = hp.isLoginFormPresent();
			Assert.assertTrue(loginFormVisible,
					"LOGOUT FAILED: Login form should be visible after logout but it is not");

			// Step 5: Assert Account Services panel is GONE — confirms session ended
			boolean dashboardStillVisible = ACMA.isAccountCreatedMyAccountExist();
			Assert.assertFalse(dashboardStillVisible,
					"LOGOUT FAILED: Account Services panel is still visible after logout — session NOT terminated");

			logger.info("Logout verified: login form visible=" + loginFormVisible
					+ ", dashboard gone=" + !dashboardStillVisible);

		} catch (Exception e) {
			logger.error("Tc_006_LogOut Test Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish Tc_006_LogOut *****************");
	}
}

