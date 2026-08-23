package pageObjects;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountRegistrationPage extends basePage{

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	
	}
	
	// Keep PageFactory elements as optional fallbacks
	@FindBy(name="customer.firstName")
	WebElement InFirstName;
	@FindBy(name="customer.lastName")
	WebElement InLastName;
	@FindBy(name="customer.address.street")
	WebElement InAddress;
	@FindBy(name="customer.address.city")
	WebElement InAddressCity;
	@FindBy(name="customer.address.state")
	WebElement InState;
	@FindBy(name="customer.address.zipCode")
	WebElement InZipCode;
	@FindBy(name="customer.phoneNumber")
	WebElement InPhoneNo;
	@FindBy(name="customer.ssn")
	WebElement InSSN;
	@FindBy(name="customer.username")
	WebElement InUserName;
	@FindBy(name="customer.password")
	WebElement InPassword;
	@FindBy(id="repeatedPassword")
	WebElement InRepeatedPassword;
	@FindBy(xpath="//input[@value='Register']")
	WebElement btnRegister;
	@FindBy(xpath="//p[contains(text(),\"Your account was created successfully. You are now logged in.\")]")
	WebElement ConfirMessage;
	
	private WebElement resolveInput(String keyword, int timeoutSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
		List<By> locators = Arrays.asList(
				By.name("customer." + keyword),
				By.id("customer." + keyword),
				By.xpath("//input[contains(translate(@id,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + keyword.toLowerCase() + "') ]"),
				By.xpath("//input[contains(translate(@name,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + keyword.toLowerCase() + "') ]"),
				By.xpath("//label[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + keyword.toLowerCase() + "')]/following::input[1]"),
				By.xpath("//input[contains(translate(@placeholder,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + keyword.toLowerCase() + "') ]")
			);
		for (By loc : locators) {
			try {
				WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(loc));
				return e;
			} catch (Exception ex) {
				// try next
			}
		}
		// as last resort, try the PageFactory field if initialized and displayed
		try {
			if (InFirstName != null && InFirstName.isDisplayed() && keyword.toLowerCase().contains("first")) return InFirstName;
			if (InLastName != null && InLastName.isDisplayed() && keyword.toLowerCase().contains("last")) return InLastName;
			if (InAddress != null && InAddress.isDisplayed() && keyword.toLowerCase().contains("address")) return InAddress;
			if (InAddressCity != null && InAddressCity.isDisplayed() && keyword.toLowerCase().contains("city")) return InAddressCity;
			if (InState != null && InState.isDisplayed() && keyword.toLowerCase().contains("state")) return InState;
			if (InZipCode != null && InZipCode.isDisplayed() && keyword.toLowerCase().contains("zip")) return InZipCode;
			if (InPhoneNo != null && InPhoneNo.isDisplayed() && keyword.toLowerCase().contains("phone")) return InPhoneNo;
			if (InSSN != null && InSSN.isDisplayed() && keyword.toLowerCase().contains("ssn")) return InSSN;
			if (InUserName != null && InUserName.isDisplayed() && keyword.toLowerCase().contains("user")) return InUserName;
			if (InPassword != null && InPassword.isDisplayed() && keyword.toLowerCase().contains("pass")) return InPassword;
		} catch (Exception ignore) {}
		throw new RuntimeException("Unable to locate input for keyword: " + keyword);
	}
	
	private void waitAndSendKeysToResolved(String keyword, String text) {
		WebElement element = resolveInput(keyword, 10);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(text);
	}
	
	public void ClickFirstName(String fName) {
		waitAndSendKeysToResolved("firstName", fName);
	}
	public void ClickLastName(String LName) {
		waitAndSendKeysToResolved("lastName", LName);
	}
	public void ClickAddress(String Address) {
		waitAndSendKeysToResolved("address.street", Address);
	}
	public void ClickAddressCity(String AddressCity) {
		waitAndSendKeysToResolved("address.city", AddressCity);
	}
	public void ClickState(String State) {
		waitAndSendKeysToResolved("address.state", State);
	}
	public void ClickZipCode(String string) {
		waitAndSendKeysToResolved("address.zipCode", String.valueOf(string));
	}
	public void ClickPhoneNo(String PhoneNo) {
		waitAndSendKeysToResolved("phoneNumber", PhoneNo);
	}
	public void ClickSSN(String SSN) {
		waitAndSendKeysToResolved("ssn", SSN);
	}
	public void ClickUserName(String UserName) {
		waitAndSendKeysToResolved("username", UserName);
	}
	public void ClickPassword(String Password) {
		waitAndSendKeysToResolved("password", Password);
	}
	public void ClickRepeatedPassword(String Password) {
		WebElement e = resolveInput("repeatedPassword", 5);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(e));
		e.clear();
		e.sendKeys(Password);
	}
	public void ClickRegister() {
		//btnRegister.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(btnRegister)).click();
	}
	public  String  getConfirMessage() {
		try {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	      
	        wait.until(ExpectedConditions.visibilityOf(ConfirMessage));
			return (ConfirMessage.getText());
		}
		catch(Exception e)
		{
			return(e.getMessage());
		}
		
	}
	
	
	
	}