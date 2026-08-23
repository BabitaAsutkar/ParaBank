package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountCreatedMyAccount;
import pageObjects.HomePage;
import testBase.baseClass;
public class Tc_002_Login extends baseClass {
	

	@Test(groups={"Regression","Sanity", "Master"})
 void verify_login(){
		logger.info("******Tc_002_Login*****************");
		try {
			HomePage hp=new HomePage(driver);
				hp.clickUsername(p.getProperty("username"));
				hp.clickPassword(p.getProperty("password"));
				hp.clickLogin();
			logger.info("**********MY Account Page********* ");	
			//	AccountCreatedMyAccount
				AccountCreatedMyAccount ACMA=new AccountCreatedMyAccount(driver);
				boolean targetPage=ACMA.isAccountCreatedMyAccountExist();
				
				Assert.assertTrue(targetPage);
				
		}
		 catch(Exception e)
	       {
			 logger.error("Test failed....");
			 logger.debug("Debug logs....");
	           Assert.fail(e.getMessage());
	       }
		logger.info("******Finish Tc_002_login*****************");
	
	
}
}
