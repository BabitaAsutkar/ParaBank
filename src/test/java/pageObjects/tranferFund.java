package pageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class tranferFund extends basePage {
	public tranferFund(WebDriver driver) {
		super(driver);
		
	}


	@FindBy(xpath="//div[@id='showForm']//h1[@class='title']")
	WebElement tranferFunds;
	@FindBy(id="amount")
	WebElement Amount;
    @FindBy(id="fromAccountId")
    WebElement FromAccountId;
    @FindBy(id="toAccountId")
    WebElement ToAccountId;
    @FindBy(xpath="//input[@value=\"Transfer\"]")
    WebElement btnTransfer;
    
    
    public void isTranferFundExist() {
        // Wait for either the visible title element or the amount input field.
        // Sometimes the page DOM may not include the title, so waiting for the amount input is a safer indicator.
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='showForm']//h1[@class='title']")),
                    ExpectedConditions.visibilityOfElementLocated(By.id("amount"))
            ));
        } catch (Exception e) {
            
        }
    }
    public void ClickfillAmount(int i) {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(Amount)).click();
		Amount.clear();
		Amount.sendKeys(String.valueOf(i));
    }
    
    public void ClickFromAccountId(int i) {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(FromAccountId));
		wait.until(d -> new Select(FromAccountId).getOptions().size() > 0);
		Select fromSelect = new Select(FromAccountId);
		fromSelect.selectByIndex(i);
    }
    
    public void ClickToAccountId(int toId) {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(ToAccountId));
		wait.until(d -> new Select(ToAccountId).getOptions().size() > 0);
		Select toSelect = new Select(ToAccountId);
		toSelect.selectByIndex(toId);
    }

    public void ClickbtnTransfer() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(btnTransfer)).click();
    }
}