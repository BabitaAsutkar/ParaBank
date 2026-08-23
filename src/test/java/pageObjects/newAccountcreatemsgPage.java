package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class newAccountcreatemsgPage extends basePage {
	@FindBy(xpath="//h1[normalize-space()=\"Account Opened!\"]")
	WebElement AccountOpened;
	@FindBy(xpath="//div[@id=\"openAccountResult\"]//p[2]")
	WebElement AccountOpenWithNo;
	
	public newAccountcreatemsgPage(WebDriver driver) {
		super(driver);
	}
	
	public void IsAccountopenExist() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(ExpectedConditions.visibilityOf(AccountOpened));
			Assert.assertTrue(AccountOpened.isDisplayed());
		} catch (Exception e) {
			try {
				String path = new testBase.baseClass().captureScreen("IsAccountopenExist_failure");
				System.out.println("Captured screenshot at: " + path);
			} catch (Exception ex) {
				System.out.println("Failed to capture screenshot: " + ex.getMessage());
			}
			throw e;
		}
	}
	public void isAccountOpenwithIsDisplayed() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(ExpectedConditions.visibilityOf(AccountOpenWithNo));
			Assert.assertTrue(AccountOpenWithNo.isDisplayed());
		} catch (Exception e) {
			try {
				String path = new testBase.baseClass().captureScreen("isAccountOpenwithIsDisplayed_failure");
				System.out.println("Captured screenshot at: " + path);
			} catch (Exception ex) {
				System.out.println("Failed to capture screenshot: " + ex.getMessage());
			}
			throw e;
		}
	}
	public String getAcountOpenWithNo() {
		String newAccountNumber=AccountOpenWithNo.getText();
		System.out.println("New Account number is:"+newAccountNumber);
		return newAccountNumber;
	}
	 

}
