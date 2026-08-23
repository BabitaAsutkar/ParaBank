package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountCreatedMyAccount extends basePage {

public AccountCreatedMyAccount(WebDriver driver) {
	super(driver);
}
@FindBy(xpath="//p[contains(text(),\"Your account was created successfully. You are now logged in.\")]\r\n"
		+ "")
WebElement ConfirMessage;

@FindBy(xpath="//h2[normalize-space()=\"Account Services\"]")
WebElement AccountServices;

@FindBy(xpath="//a[normalize-space()='Open New Account']")
WebElement OpenNewAccount;
@FindBy(xpath="//a[@href='transfer.htm']")
WebElement TransferFund;
@FindBy(xpath="//a[normalize-space()=\"Log Out\"]")
WebElement LogOut;

public boolean isAccountCreatedMyAccountExist() {
	try {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(AccountServices));
		return true;
	}
	catch(Exception e) {
		return false;
	}
	
}



public String clickOpenNewAccount() {
	try {
		WebDriverWait wait =new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(OpenNewAccount)).click();
		return("Click on the OpenNewAccount");
	}
	catch(Exception e) {
		return(e.getMessage());
	}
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

public void clickLogOut() {
	try {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(LogOut)).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(org.openqa.selenium.By.xpath("//input[@name='username']")));
	} catch(Exception e) {
		
	}
}
public void clickTransferFund() {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.elementToBeClickable(TransferFund)).click();
}





}