package testBase;


import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;

import java.util.AbstractCollection;
import java.util.Date;
import java.util.Properties;


import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import pageObjects.AccountCreatedMyAccount;
import pageObjects.HomePage;
public class baseClass {
	public static  WebDriver driver;
	// initialize Log4j2 logger as a static final to ensure it's available
	// for all methods and to avoid needing to set it inside setup()
	public static final Logger logger = LogManager.getLogger(baseClass.class);
	public Properties p;
	
	
	@BeforeClass(groups={"Regression","Sanity","Master","DDT"})
	@Parameters({"os","browser"})
	public void setup(@Optional("Windows") String os, @Optional("chrome") String br) throws IOException {
		
		//Loading config.properties file
		
		FileReader file=new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		try {
			p.load(file);
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
		 // ensure parameters have sensible defaults when not provided by TestNG
		 	 	 
		 // for a remote environment selenium grid
		 String executionEnv = p.getProperty("execution_env").trim().toLowerCase();
		 	 
		 if(executionEnv.equals("remote"))
		 {
		      // Use hubURL from config (if provided) and ensure proper /wd/hub path
		      String hubUrl = p.getProperty("hubURL", "http://localhost:4444/wd/hub").trim();
		      // check hub /status first to give a clearer error if hub is not reachable
		      String hubBase = hubUrl.replaceAll("/wd/hub/?$", "");
		      String statusUrl = hubBase + "/status";
		      try {
		          HttpURLConnection conn = (HttpURLConnection) new URL(statusUrl).openConnection();
		          conn.setConnectTimeout(5000);
		          conn.setReadTimeout(5000);
		          conn.setRequestMethod("GET");
		          int code = conn.getResponseCode();
		          if (code != 200) {
		              logger.error("Selenium Grid status returned HTTP " + code + " for " + statusUrl);
		              throw new RuntimeException("Selenium Grid not available or unhealthy at " + statusUrl + " (HTTP " + code + ")");
		          }
		      } catch (Exception e) {
		          logger.error("Unable to reach Selenium Grid at: " + statusUrl + " - " + e.getMessage());
		          throw new RuntimeException("Unable to reach Selenium Grid at: " + statusUrl + ". Ensure the grid is running and hubURL is correct.", e);
		      }
		      
		      // Create browser-specific Options (W3C compliant) instead of legacy DesiredCapabilities
		      MutableCapabilities options = null;
		      try {
		          switch(br.toLowerCase()) 
		          {
		          case "chrome" :
		              ChromeOptions chromeOptions = new ChromeOptions();
		              chromeOptions.setPlatformName(os.equalsIgnoreCase("windows")?Platform.WIN11.name():os.equalsIgnoreCase("mac")?Platform.MAC.name():Platform.LINUX.name());
		              options = chromeOptions;
		              break;
		          case "edge" :
		              EdgeOptions edgeOptions = new EdgeOptions();
		              edgeOptions.setPlatformName(os.equalsIgnoreCase("windows")?Platform.WIN11.name():os.equalsIgnoreCase("mac")?Platform.MAC.name():Platform.LINUX.name());
		              options = edgeOptions;
		              break;
		          case "firefox" :
		              FirefoxOptions firefoxOptions = new FirefoxOptions();
		              firefoxOptions.setPlatformName(os.equalsIgnoreCase("windows")?Platform.WIN11.name():os.equalsIgnoreCase("mac")?Platform.MAC.name():Platform.LINUX.name());
		              options = firefoxOptions;
		              break;
		         default :  logger.error("No matching browser for remote execution: " + br); throw new RuntimeException("No matching browser for remote execution: " + br);
		          }
		          
		          try {
		              driver = new RemoteWebDriver(new URL(hubUrl), options);
		              logger.info("Remote WebDriver initialized for Selenium Grid at: " + hubUrl + " with browser " + br + " on OS " + os);
		          } catch (Exception e) {
		              logger.error("Failed to initialize RemoteWebDriver. Hub URL: " + hubUrl + " - " + e.getMessage());
		              throw new RuntimeException("Unable to initialize RemoteWebDriver. Check Selenium Grid hub at " + hubUrl, e);
		          }
		      } catch (RuntimeException re) {
		          throw re; // bubble up
		      } catch (Exception e) {
		          logger.error("Error preparing remote capabilities: " + e.getMessage());
		          throw new RuntimeException("Error preparing remote capabilities", e);
		      }

	 	 }
		else if(executionEnv.equals("local"))
    {
	  //local execution 	  
	  switch(br.toLowerCase())
		     {
		     case "chrome" : driver=new ChromeDriver(); break;
		     case "edge"  : driver=new EdgeDriver(); break;
		     case "firefox"  : driver=new FirefoxDriver(); break;
		     default: System.out.println("Invalid browser name.."); return;
		     }
	  logger.info("Local WebDriver initialized - Browser: " + br);
    }
	//local stop
	  	  
	 driver.manage().deleteAllCookies();
	 driver.manage().window().maximize();
	 	 
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 	 
	 driver.get(p.getProperty("appURL"));//reading url form config.properties file
	}
	
	
	

	@AfterClass(groups={"Regression","Sanity","Master"})
public void tearDown() {
		driver.quit();
		
	}
public String randomString() {
		
		String generatedString =RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}

	public String randomAddress() {
		
		String generatedString =RandomStringUtils.randomAlphabetic(10);
		return generatedString;
	}

	public String randomState() {
		
		String generatedString =RandomStringUtils.randomAlphabetic(7);
		return generatedString;
	}

	public String randomCity() {
		
		String generatedString =RandomStringUtils.randomAlphabetic(8);
		return generatedString;
	}
	
	
    public String randomNumber() {
		
	    String generatedNumber =RandomStringUtils.randomNumeric(10);
		return generatedNumber;
	}
 public String randomZipCode() {
		
	    String generatedNumber =RandomStringUtils.randomNumeric(5);
		return generatedNumber;
	}
    public String randomSSN() {
		 String genratedSSN= RandomStringUtils.randomNumeric(3)+"-"+RandomStringUtils.randomNumeric(3)+"-"+RandomStringUtils.randomNumeric(3);
		 return genratedSSN;
    }
    
   public String randomAlphaNumeric() {
	   String genratedString= RandomStringUtils.randomNumeric(3);
	   String generatedNumber =RandomStringUtils.randomAlphabetic(5);
       return (genratedString+"@"+generatedNumber);
   }



public String captureScreen(String tname) throws IOException {
	
	String timeStamp= new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
	
	TakesScreenshot takesScreenshot=(TakesScreenshot) driver;
	File sourceFile=takesScreenshot.getScreenshotAs(OutputType.FILE);
	
	String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+tname+"_"+ timeStamp +".png";
	File targetFile=new File(targetFilePath);
	
	sourceFile.renameTo(targetFile);
	
	return targetFilePath;
}
/*	
void verify_login(){
	logger.info("******Add login for global *****************");
	try {
		HomePage hp=new HomePage(driver);
			hp.clickUsername(p.getProperty("username"));
			hp.clickPassword(p.getProperty("password"));
			hp.clickLogin();
		logger.info("**********MY Account Page********* ");	
		//	AccountCreatedMyAccount
			AccountCreatedMyAccount ACMA=new AccountCreatedMyAccount(driver);
			boolean targetPage=ACMA.isAccountCreatedMyAccountExist();
			
			Assert.assertTrue(targetPage);
			
	}
	 catch(Exception e)
       {
		 logger.error("Test failed....");
		 logger.debug("Debug logs....");
           Assert.fail(e.getMessage());
       }
	logger.info("******Add login for global *****************");
}*/
}