package pageObjects;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class tranferCompletedPage extends basePage {
	
	public tranferCompletedPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//h1[normalize-space()='Transfer Complete!']")
	WebElement HeadingTF;
	@FindBy(id="amountResult")
	WebElement TransferAmount;
	@FindBy(id="fromAccountIdResult")
	WebElement FromAccount;
	@FindBy(id="toAccountIdResult")
	WebElement ToAccount;
	@FindBy(xpath="//div[@id=\"showResult\"]//p[1]")
	WebElement ShowResult;
	
	
	public void IsExistHeading(){
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(HeadingTF));
		 
		
	}
	public void IsExistSubHeading(){
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(ShowResult));
		 
		
	}
	public void IsCorrectTransferAmount(int i) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(TransferAmount));
		String text = TransferAmount.getText().replaceAll("[^0-9.]", "");
		if (!text.isEmpty()) {
			double actual = Double.parseDouble(text);
			assertEquals(actual, (double) i, "Expected transfer amount to match");
		}
	}

}
