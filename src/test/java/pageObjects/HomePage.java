package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends basePage {
	
public HomePage(WebDriver driver) {
	super(driver);
	
}
@FindBy(xpath="//a[normalize-space()='Register']")
WebElement LinkRegister;
@FindBy(xpath="//input[@name=\"username\"]")
WebElement LinUsername;
@FindBy(xpath="//input[@name=\"password\"]")
WebElement LinPassword;
@FindBy(xpath="//input[@value=\"Log In\"]")
WebElement btnLogin;
@FindBy(xpath="//a[normalize-space()=\"Forgot login info?\"]")
WebElement ForgotPwd;

public void clickregister() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(LinkRegister)).click();
	//LinkRegister.click();
}
public void clickUsername(String Username) {
	if (Username == null) {
		Username = "";
	}
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(LinUsername));
	LinUsername.sendKeys(Username);
}
public void clickPassword(String Password) {
	if (Password == null) {
		Password = "";
	}
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(LinPassword));
	LinPassword.sendKeys(Password);
}
public void clickLogin() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(btnLogin)).click();
	
}
public void clickForgotPwd() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(ForgotPwd)).click();

}
 

public void clearUsername() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(LinUsername));
	try { LinUsername.clear(); } catch(Exception e) { /* best-effort */ }
}

public void clearPassword() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOf(LinPassword));
	try { LinPassword.clear(); } catch(Exception e) { /* best-effort */ }
}


public boolean isLoginFormPresent() {
	try {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(LinUsername));
		return true;
	} catch(Exception e) {
		return false;
	}
}

}