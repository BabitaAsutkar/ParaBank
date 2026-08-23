package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountCreatedMyAccount;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import pageObjects.OpenNewAccountPage;
import pageObjects.newAccountcreatemsgPage;
import pageObjects.tranferCompletedPage;
import pageObjects.tranferFund;
import testBase.baseClass;

public class Tc_007_EndtoEndFinicial extends baseClass {
	
	@Test(groups = {"Regression", "Master", "EndToEnd"})
	void verify_EndToEndFinicial() {
		logger.info("******* Starting TC_007_EndToEnd Test *********");
		try {
			logger.info("******* Step 1: Account Registration *********");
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
			
			String username = randomString().toUpperCase();
			regPage.ClickUserName(username);
			String password = randomAlphaNumeric();
			regPage.ClickPassword(password);
			regPage.ClickRepeatedPassword(password);
			regPage.ClickRegister();
			
			String confmsg = regPage.getConfirMessage();
			Assert.assertEquals(confmsg, "Your account was created successfully. You are now logged in.");
			logger.info("******* Step 1 Complete *********");
			 
			logger.info("******* Step 2: Logout & Relogin *********");
			AccountCreatedMyAccount ACMA = new AccountCreatedMyAccount(driver);
			ACMA.clickLogOut();
			
			hp.clickUsername(username);
			hp.clickPassword(password);
			hp.clickLogin();
			Assert.assertTrue(ACMA.isAccountCreatedMyAccountExist());
			logger.info("******* Step 2 Complete *********");
			
			logger.info("******* Step 3: Open New Savings Account *********");
			OpenNewAccountPage OPA = new OpenNewAccountPage(driver);
			OPA.clicklnkOpenNewAccount();
			OPA.selectTypeOfAccount1("SAVINGS");
			OPA.selecttranfer1000r(0);
			OPA.clickbtnOpenNewAccount();
			
			newAccountcreatemsgPage newAccmsg = new newAccountcreatemsgPage(driver);
			newAccmsg.IsAccountopenExist();
			newAccmsg.isAccountOpenwithIsDisplayed();
			String accountNumber = newAccmsg.getAcountOpenWithNo();
			Assert.assertNotNull(accountNumber, "Account number should not be null");
			logger.info("******* Step 3 Complete: Account #" + accountNumber + " *********");
			
			logger.info("******* Step 4: Transfer Funds *********");
			ACMA.clickTransferFund();
			tranferFund TF = new tranferFund(driver);
			TF.isTranferFundExist();
			TF.ClickfillAmount(200);
			TF.ClickFromAccountId(0);
			TF.ClickToAccountId(0);
			TF.ClickbtnTransfer();
			
			tranferCompletedPage tCP = new tranferCompletedPage(driver);
			tCP.IsExistHeading();
			tCP.IsCorrectTransferAmount(200);
			logger.info("******* Step 4 Complete *********");
			
		} catch (Exception e) {
			logger.error("Tc_007_EndtoEndFinicial Test Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finished TC_007_EndToEnd Test *****************");
	}
}
