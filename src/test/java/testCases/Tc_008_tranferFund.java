package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountCreatedMyAccount;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import pageObjects.tranferCompletedPage;
import pageObjects.tranferFund;
import testBase.baseClass;

public class Tc_008_tranferFund extends baseClass {

	/**
	 * TC_008a: Happy path — transfer $200 between TWO DIFFERENT accounts.
	 * BUG FIX: Previously transferred from account[0] TO account[0] (same account).
	 * Fixed to use account[0] as source and account[1] as destination.
	 */
	@Test(priority = 1, groups = {"Regression", "Master", "Transfer"})
	void Verify_tranferFund_TwoDifferentAccounts() {
		logger.info("****** Starting Tc_008a: Transfer between different accounts *****************");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickUsername(p.getProperty("username"));
			hp.clickPassword(p.getProperty("password"));
			hp.clickLogin();

			AccountCreatedMyAccount ACMA = new AccountCreatedMyAccount(driver);
			if (!ACMA.isAccountCreatedMyAccountExist()) {
				logger.info("Config user login failed — registering a new account...");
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
				String password = randomAlphaNumeric();
				regPage.ClickPassword(password);
				regPage.ClickRepeatedPassword(password);
				regPage.ClickRegister();
			}

			// Navigate to Transfer Funds page
			ACMA.clickTransferFund();
			tranferFund TF = new tranferFund(driver);
			TF.isTranferFundExist();

			// Transfer $200 FROM account[0] TO account[1] (different accounts!)
			TF.ClickfillAmount(200);
			TF.ClickFromAccountId(0);  // source: first account
			TF.ClickToAccountId(1);    // destination: SECOND account (BUG FIX: was 0)
			TF.ClickbtnTransfer();

			tranferCompletedPage tCP = new tranferCompletedPage(driver);
			tCP.IsExistHeading();
			tCP.IsCorrectTransferAmount(200);
			logger.info("Transfer of $200 between different accounts verified successfully");

		} catch (Exception e) {
			logger.error("Tc_008a Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish Tc_008a *****************");
	}

	/**
	 * TC_008b: Negative — attempt to transfer $0.
	 * Expected: ParaBank should show a validation error.
	 */
	@Test(priority = 2, groups = {"Regression", "Master", "Transfer"})
	void Verify_tranferFund_ZeroAmount() {
		logger.info("****** Starting Tc_008b: Transfer $0 (negative test) *****************");
		try {
			HomePage hp = new HomePage(driver);
			hp.clickUsername(p.getProperty("username"));
			hp.clickPassword(p.getProperty("password"));
			hp.clickLogin();

			AccountCreatedMyAccount ACMA = new AccountCreatedMyAccount(driver);
			Assert.assertTrue(ACMA.isAccountCreatedMyAccountExist(),
					"Pre-condition: User must be logged in for TC_008b");

			ACMA.clickTransferFund();
			tranferFund TF = new tranferFund(driver);
			TF.isTranferFundExist();

			// Attempt to transfer $0
			TF.ClickfillAmount(0);
			TF.ClickFromAccountId(0);
			TF.ClickToAccountId(1);
			TF.ClickbtnTransfer();

			// Verify the "Transfer Complete!" heading does NOT appear — $0 should fail
			tranferCompletedPage tCP = new tranferCompletedPage(driver);
			boolean transferCompleted = false;
			try {
				tCP.IsExistHeading();
				transferCompleted = true; // if no exception, heading appeared
			} catch (Exception e) {
				transferCompleted = false; // expected — $0 should be rejected
			}
			Assert.assertFalse(transferCompleted,
					"NEGATIVE TEST FAILED: Transfer of $0 should NOT complete successfully");
			logger.info("TC_008b: $0 transfer correctly blocked by the application");

		} catch (AssertionError ae) {
			throw ae; // re-throw assertion failures
		} catch (Exception e) {
			logger.error("Tc_008b Failed unexpectedly: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish Tc_008b *****************");
	}
}

