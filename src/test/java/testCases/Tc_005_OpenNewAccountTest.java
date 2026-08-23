package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountCreatedMyAccount;
import pageObjects.HomePage;
import pageObjects.OpenNewAccountPage;
import pageObjects.newAccountcreatemsgPage;
import testBase.baseClass;


public class Tc_005_OpenNewAccountTest extends baseClass{
    
    @Test(priority = 1, groups = {"Regression", "Master", "OpenAccount"})
    void verify_NewAccount() {
        logger.info("******Tc_005_OpenNewAccountTest*****************");
     try { 
    	 // Use credentials from config.properties — never hardcode usernames
    	 HomePage hp = new HomePage(driver);
			hp.clickUsername(p.getProperty("username"));
			hp.clickPassword(p.getProperty("password"));
			hp.clickLogin();
        
         OpenNewAccountPage OPA=new OpenNewAccountPage(driver);
       
         OPA.clicklnkOpenNewAccount();
         WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
         wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("type")));
         OPA.selectTypeOfAccount1("SAVINGS");
         OPA.selecttranfer1000r(0);
         
         OPA.clickbtnOpenNewAccount();
         
         newAccountcreatemsgPage newAccmsg=new newAccountcreatemsgPage(driver);
         newAccmsg.isAccountOpenwithIsDisplayed();
         newAccmsg.IsAccountopenExist();
         String accountNumber = newAccmsg.getAcountOpenWithNo();
         Assert.assertNotNull(accountNumber, "Account number should not be null");
    
     }
      catch(Exception e)
       {
         logger.error("Test failed....");
         logger.debug("Debug logs....");
          Assert.fail(e.getMessage());
       }
        logger.info("****** Finish TC_005 Savings Account *****************");
    }

    @Test(priority = 2, groups = {"Regression", "Master", "OpenAccount"})
    void verify_NewCheckingAccount() {
        logger.info("****** Tc_005b: Open New CHECKING Account *****************");
        try {
            // Login using config credentials
            HomePage hp = new HomePage(driver);
            hp.clickUsername(p.getProperty("username"));
            hp.clickPassword(p.getProperty("password"));
            hp.clickLogin();

            OpenNewAccountPage OPA = new OpenNewAccountPage(driver);
            OPA.clicklnkOpenNewAccount();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("type")));

            // Select CHECKING account type
            OPA.selectTypeOfAccount1("CHECKING");
            OPA.selecttranfer1000r(0);
            OPA.clickbtnOpenNewAccount();

            newAccountcreatemsgPage newAccmsg = new newAccountcreatemsgPage(driver);
            newAccmsg.IsAccountopenExist();
            newAccmsg.isAccountOpenwithIsDisplayed();
            String accountNumber = newAccmsg.getAcountOpenWithNo();
            Assert.assertNotNull(accountNumber, "Checking account number should not be null");
            Assert.assertFalse(accountNumber.trim().isEmpty(), "Checking account number should not be empty");
            logger.info("New CHECKING account number: " + accountNumber);

        } catch (Exception e) {
            logger.error("verify_NewCheckingAccount Failed: " + e.getMessage());
            Assert.fail(e.getMessage());
        }
        logger.info("****** Finish Tc_005b CHECKING Account *****************");
    }
}