package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class OpenNewAccountPage extends basePage {
	
	public OpenNewAccountPage(WebDriver driver) {
		super(driver);
	
	}
	
	@FindBy(xpath="//h1[normalize-space()='Open New Account']")
	WebElement txtOPenNewAccount;
	@FindBy(xpath="//select[@id=\"type\"]")  
	WebElement TypeOfAccount;
	@FindBy(id = "fromAccountId")
    WebElement accountId;
	@FindBy(xpath="//a[normalize-space()='Open New Account']")
     WebElement lnkopenNewAccount;
	@FindBy(xpath = "//input[@value='Open New Account' or @type='submit']")
    WebElement btnOpenNewAccount;
	
	public void VisibilityOftxt() {
		txtOPenNewAccount.isDisplayed();
		Assert.assertEquals(txtOPenNewAccount,"Open New Account");
	}
	

	public void accountId(By accountValue) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         wait.until(ExpectedConditions.visibilityOfElementLocated(accountValue));
		Select dropdownAid=new Select(accountId);
		//dropdownAid.selectByValue(accountValue);
	}
	public void clicklnkOpenNewAccount() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(lnkopenNewAccount)).click();
		
	}
	
	public void clickbtnOpenNewAccount() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(btnOpenNewAccount)).click();
	}

	public void selectTypeOfAccount1(String accountType) {
		wait.until(ExpectedConditions.visibilityOf(TypeOfAccount));
		Select dropdown = new Select(TypeOfAccount); 
		dropdown.selectByVisibleText(accountType); 
		String selectionText = dropdown.getFirstSelectedOption().getText();
		Assert.assertEquals(selectionText, accountType, "Dropdown selection verification failed!");
	}
	
	public void selecttranfer1000r(int index) {
		wait.until(ExpectedConditions.elementToBeClickable(accountId));
		wait.until(d -> new Select(accountId).getOptions().size() > index);
		Select selectAccount = new Select(accountId);
		selectAccount.selectByIndex(index); 
	}/*
public void selecttranfer1000r(int index) {
    // 1. Locate the dropdown element (assuming it uses the ID 'fromAccountId')
    WebElement transferDropdown = driver.findElement(By.id("fromAccountId"));
    
    // 2. Create a wait timer for up to 10 seconds
    org.openqa.selenium.support.ui.WebDriverWait wait = 
        new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10));
    
    // 3. Wait until the dropdown has at least the number of options you want to select
    wait.until(d -> new org.openqa.selenium.support.ui.Select(transferDropdown).getOptions().size() > index);
    
    // 4. Safely select the index now that it is loaded
    org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(transferDropdown);
    select.selectByIndex(index);
}
	*/
	
	
	

	

}