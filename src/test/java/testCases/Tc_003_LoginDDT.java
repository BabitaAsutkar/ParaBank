package testCases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pageObjects.AccountCreatedMyAccount;
import pageObjects.HomePage;
import testBase.baseClass;
import utilities.DataProviders; // <- correct data provider class
@Test(groups={"Regression","DDT", "Master"})
public class Tc_003_LoginDDT extends baseClass
{
	HomePage hp;
	
	@BeforeMethod
	public void beforeEach() {
		// ensure each test starts at the login URL and login form is visible
		driver.get(p.getProperty("appURL"));
		hp = new HomePage(driver);
		if(!hp.isLoginFormPresent()) {
			// try to navigate and wait a bit
			driver.navigate().refresh();
		}
	}
	
	@AfterMethod
	public void afterEach() {
		// best-effort: if user is logged in, logout so next iteration starts fresh
		try {
			AccountCreatedMyAccount ac = new AccountCreatedMyAccount(driver);
			if(ac.isAccountCreatedMyAccountExist()) {
				ac.clickLogOut();
				// ensure returned to login page
				driver.get(p.getProperty("appURL"));
			}
		} catch(Exception e) {
			// swallow - cleanup best effort
		}
	}
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class)
	 public void verify_LoginDDT(String username,String password,String exp) throws InterruptedException
	 {
		 logger.info("******Starting Tc_003_LoginDDT*****************");
		try {
			HomePage hp=new HomePage(driver);
			hp.clearUsername();
			hp.clearPassword();
			hp.clickUsername(username);
			hp.clickPassword(password);
			hp.clickLogin();
			// small wait to allow page to load/transition
			Thread.sleep(1000);
		logger.info("**********MY Account Page********* ");
			//	AccountCreatedMyAccount
				AccountCreatedMyAccount ACMA=new AccountCreatedMyAccount(driver);
				boolean targetPage=ACMA.isAccountCreatedMyAccountExist();
				
				if(exp.equalsIgnoreCase("Valid")) 
		     	{
				   if(targetPage==true)
				   {
					   Assert.assertTrue(true, "Valid login succeeded as expected");
					   ACMA.clickLogOut();
					   // after logout, navigate back to login page for next iteration
					   driver.get(p.getProperty("appURL"));
				   }
				   else
				   {
					   Assert.fail("LOGIN FAILED: Expected valid login for user '" + username + "' but dashboard was NOT displayed");
				   }
		        }
				
				if(exp.equalsIgnoreCase("Invalid"))
			     {
					if(targetPage==true)
			      	{
						 Assert.fail("SECURITY ISSUE: Invalid credentials for '" + username + "' logged in successfully — access should have been denied");
						   ACMA.clickLogOut();
						   // ensure returned to login for next iteration
						   driver.get(p.getProperty("appURL"));
				      }
				      else
				      {
						   Assert.assertTrue(true, "Invalid login correctly rejected as expected");
				      }
				}
				
		 }
		catch(Exception e) {
			logger.error("Exception in verify_LoginDDT: ", e);
			Assert.fail(e.getMessage());
		}
 
		
		logger.info("******Tc_003_LoginDDT Finished*****************");
	 }
     
}