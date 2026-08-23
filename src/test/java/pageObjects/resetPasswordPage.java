package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class resetPasswordPage extends basePage {

	public resetPasswordPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id=\"firstName\"]")
	WebElement FName;
	@FindBy(xpath = "//input[@id='lastName']")
	WebElement LName;
	@FindBy(xpath = "//input[@id='address.street']")
	WebElement Address;
	@FindBy(xpath = "//input[@id='address.city']")
	WebElement city;
	@FindBy(xpath = "//input[@id='address.state']")
	WebElement state;
	@FindBy(xpath = "//input[@id='address.zipCode']")
	WebElement zipCode;
	@FindBy(xpath = "//input[@id='ssn']")
	WebElement ssn;
	@FindBy(xpath = "//input[@value=\"Find My Login Info\"]")
	WebElement btnSubmit;

	// Result message elements — ParaBank either shows the user's info or an error
	@FindBy(xpath = "//div[@id='rightPanel']//p")
	WebElement resultMessage;
	@FindBy(xpath = "//div[@id='rightPanel']//span[@class='error']")
	WebElement errorMessage;

	public void clickFName(String Fname) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(FName));
		FName.clear();
		FName.sendKeys(Fname);
	}

	public void clickLName(String Lname) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(LName));
		LName.clear();
		LName.sendKeys(Lname);
	}

	public void clickAddresss(String address) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(Address));
		Address.clear();
		Address.sendKeys(address);
	}

	public void clickcity(String City) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(city));
		city.clear();
		city.sendKeys(City);
	}

	public void clickstate(String State) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(state));
		state.clear();
		state.sendKeys(State);
	}

	public void clickzipCode(String zipcode) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(zipCode));
		zipCode.clear();
		zipCode.sendKeys(zipcode);
	}

	public void clickssn(String SSN) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(ssn));
		ssn.clear();
		ssn.sendKeys(SSN);
	}

	public void clickbtn() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(btnSubmit)).click();
	}

	/**
	 * Returns the result message shown after forgot-password form submission.
	 * ParaBank shows either the user's login info or a "Customer Lookup Error" message.
	 * Returns null if neither result panel appears within timeout.
	 */
	public String getResultMessage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		try {
			// Wait for either a success paragraph OR an error span to appear
			wait.until(ExpectedConditions.or(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='rightPanel']//p")),
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='rightPanel']//span[@class='error']")),
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='rightPanel']//b"))
			));

			// Try error span first (e.g. "Customer Lookup Error" / "No results")
			try {
				if (errorMessage.isDisplayed()) {
					return errorMessage.getText().trim();
				}
			} catch (Exception ignored) {}

			// Fall back to paragraph text (success case)
			try {
				if (resultMessage.isDisplayed()) {
					return resultMessage.getText().trim();
				}
			} catch (Exception ignored) {}

			// Final fallback: grab any visible text in rightPanel
			try {
				WebElement rightPanel = driver.findElement(By.id("rightPanel"));
				String text = rightPanel.getText().trim();
				return text.isEmpty() ? null : text;
			} catch (Exception ignored) {}

			return null;
		} catch (Exception e) {
			return null;
		}
	}

	/**
	 * Checks if the forgot-password result shows a "no results" / error message.
	 */
	public boolean isErrorMessageDisplayed() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(errorMessage));
			return errorMessage.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
}
