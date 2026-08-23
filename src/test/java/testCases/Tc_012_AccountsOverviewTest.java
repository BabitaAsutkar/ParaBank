package testCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountCreatedMyAccount;
import pageObjects.HomePage;
import testBase.baseClass;

/**
 * TC_012: Account Services Navigation Tests.
 * Covers: Accounts Overview page load, account table presence,
 *         Find Transactions, Request Loan, Update Contact Info navigation.
 * Note: These pages were NEVER tested before in this framework.
 */
public class Tc_012_AccountsOverviewTest extends baseClass {

	/**
	 * Helper method — login and return ACMA page object.
	 */
	private AccountCreatedMyAccount loginWithConfigUser() {
		HomePage hp = new HomePage(driver);
		hp.clearUsername();
		hp.clearPassword();
		hp.clickUsername(p.getProperty("username"));
		hp.clickPassword(p.getProperty("password"));
		hp.clickLogin();
		return new AccountCreatedMyAccount(driver);
	}

	/**
	 * TC_012a: Navigate to Accounts Overview page.
	 * Expected: Page loads, heading "Accounts Overview" visible, account table present.
	 */
	@Test(priority = 1, groups = {"Regression", "Master", "AccountServices"})
	void verify_AccountsOverview_PageLoad() {
		logger.info("****** Starting TC_012a: Accounts Overview Page Load *****************");
		try {
			AccountCreatedMyAccount ACMA = loginWithConfigUser();
			Assert.assertTrue(ACMA.isAccountCreatedMyAccountExist(),
					"Pre-condition: User must be logged in");

			// Click Accounts Overview link
			driver.findElement(By.xpath("//a[normalize-space()='Accounts Overview']")).click();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Verify page heading
			WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//h1[normalize-space()='Accounts Overview']")));
			Assert.assertTrue(heading.isDisplayed(),
					"'Accounts Overview' heading must be visible on the page");

			// Verify account table is present
			WebElement table = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.id("accountTable")));
			Assert.assertTrue(table.isDisplayed(),
					"Account table must be visible on Accounts Overview page");

			logger.info("TC_012a PASSED: Accounts Overview page loaded with table");

		} catch (Exception e) {
			logger.error("TC_012a Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_012a *****************");
	}

	/**
	 * TC_012b: Navigate to Find Transactions page.
	 * Expected: Page loads, Find Transactions form visible.
	 */
	@Test(priority = 2, groups = {"Regression", "Master", "AccountServices"})
	void verify_FindTransactions_PageLoad() {
		logger.info("****** Starting TC_012b: Find Transactions Page Load *****************");
		try {
			AccountCreatedMyAccount ACMA = loginWithConfigUser();
			Assert.assertTrue(ACMA.isAccountCreatedMyAccountExist(),
					"Pre-condition: User must be logged in");

			// Click Find Transactions link
			driver.findElement(By.xpath("//a[normalize-space()='Find Transactions']")).click();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Verify page heading
			WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//h1[normalize-space()='Find Transactions']")));
			Assert.assertTrue(heading.isDisplayed(),
					"'Find Transactions' heading must be visible on the page");

			logger.info("TC_012b PASSED: Find Transactions page loaded successfully");

		} catch (Exception e) {
			logger.error("TC_012b Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_012b *****************");
	}

	/**
	 * TC_012c: Navigate to Request Loan page.
	 * Expected: Loan application form is displayed.
	 */
	@Test(priority = 3, groups = {"Regression", "Master", "AccountServices"})
	void verify_RequestLoan_PageLoad() {
		logger.info("****** Starting TC_012c: Request Loan Page Load *****************");
		try {
			AccountCreatedMyAccount ACMA = loginWithConfigUser();
			Assert.assertTrue(ACMA.isAccountCreatedMyAccountExist(),
					"Pre-condition: User must be logged in");

			// Click Request Loan link
			driver.findElement(By.xpath("//a[normalize-space()='Request Loan']")).click();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Verify page heading
			WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//h1[normalize-space()='Apply for a Loan']")));
			Assert.assertTrue(heading.isDisplayed(),
					"'Apply for a Loan' heading must be visible on the page");

			// Verify loan amount input is present
			WebElement loanAmount = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.id("amount")));
			Assert.assertTrue(loanAmount.isDisplayed(),
					"Loan amount input field must be visible on Request Loan page");

			logger.info("TC_012c PASSED: Request Loan page loaded with form");

		} catch (Exception e) {
			logger.error("TC_012c Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_012c *****************");
	}

	/**
	 * TC_012d: Navigate to Update Contact Info page.
	 * Expected: Form is pre-populated with user's existing data.
	 */
	@Test(priority = 4, groups = {"Regression", "Master", "AccountServices"})
	void verify_UpdateContactInfo_PageLoad() {
		logger.info("****** Starting TC_012d: Update Contact Info Page Load *****************");
		try {
			AccountCreatedMyAccount ACMA = loginWithConfigUser();
			Assert.assertTrue(ACMA.isAccountCreatedMyAccountExist(),
					"Pre-condition: User must be logged in");

			// Click Update Contact Info link
			driver.findElement(By.xpath("//a[normalize-space()='Update Contact Info']")).click();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Verify page heading
			WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//h1[normalize-space()='Update Profile']")));
			Assert.assertTrue(heading.isDisplayed(),
					"'Update Profile' heading must be visible on the page");

			// Verify form fields are present and pre-populated
			WebElement firstNameField = driver.findElement(
					By.xpath("//input[@id='customer.firstName']"));
			String existingFirstName = firstNameField.getAttribute("value");
			Assert.assertNotNull(existingFirstName,
					"First name field must be pre-populated with user data");
			Assert.assertFalse(existingFirstName.trim().isEmpty(),
					"First name field must NOT be empty — should show existing user data");

			logger.info("TC_012d PASSED: Update Contact Info page loaded with pre-populated data: " + existingFirstName);

		} catch (Exception e) {
			logger.error("TC_012d Failed: " + e.getMessage());
			Assert.fail(e.getMessage());
		}
		logger.info("****** Finish TC_012d *****************");
	}
}
