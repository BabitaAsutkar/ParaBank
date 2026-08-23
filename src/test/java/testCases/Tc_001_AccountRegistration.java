package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.baseClass;

public class Tc_001_AccountRegistration extends baseClass{
	
	@Test(priority= 1,groups={"Regression", "Master" ,"Registration"})
	void verify_AccountRegistration() {
		logger.info("******Tc_001_AccountRegistration*****************");
		try {
		HomePage hp=new HomePage(driver);
		hp.clickregister();
		 AccountRegistrationPage  regPage=new AccountRegistrationPage( driver); 
		   regPage.ClickFirstName(randomString().toUpperCase());
			regPage.ClickLastName(randomString().toUpperCase());
			regPage.ClickAddress(randomAddress().toUpperCase());
			regPage.ClickAddressCity(randomCity().toUpperCase());
			regPage.ClickState( randomState().toUpperCase());
			regPage.ClickZipCode(randomZipCode());
			regPage.ClickPhoneNo(randomNumber());
			regPage. ClickSSN(randomSSN());
			regPage.ClickUserName(randomString().toUpperCase());
			String password=randomAlphaNumeric();
			regPage. ClickPassword( password);
			regPage.ClickRepeatedPassword(password);
			regPage.ClickRegister();
			String confmsg= regPage.getConfirMessage();
			Assert.assertEquals(confmsg,"Your account was created successfully. You are now logged in.");

	}
	
		 catch(Exception e)
	       {
			 logger.error("Test failed....");
			// logger.debug("Debug logs....");
	           Assert.fail(e.getMessage());
	       }
		
		logger.info("******Finish Tc_001_AccountRegistration*****************");
	}
	
	  
	
	
	

	
}