package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.baseClass;

public class ExtentReportManager  implements ITestListener {
	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	
	String repName;
	
	public void onStart(ITestContext TestContext) {
		 /*SimpleDataFormate df=new SimpleDataFormat("yyyy.MM.dd.HH.mm.ss");
		   Date dt=new Date();
		  String currentdatetimestamp=df.format(dt)*/
	
		String timeStamp =new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());//time stamp
		repName = "Test-Report-"+timeStamp+".html";
		sparkReporter=new ExtentSparkReporter(".\\reports\\"+repName); //Specify location of the report
		
		sparkReporter.config().setDocumentTitle("ParaBank automation report"); //title of the report
		sparkReporter.config().setReportName("ParaBank functional testing"); //name of the report
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Application","ParaBank");
		extent.setSystemInfo("Module","Admin");
		extent.setSystemInfo("Sub Module","Customers");
		extent.setSystemInfo("User Name",System.getProperty("user.name"));
		extent.setSystemInfo("Environment", "QA");
		
		
		if (TestContext.getCurrentXmlTest() != null) {
			String os = TestContext.getCurrentXmlTest().getParameter("os");
			if (os != null) extent.setSystemInfo("Operating System", os);
			
			String browser = TestContext.getCurrentXmlTest().getParameter("browser");
			if (browser != null) extent.setSystemInfo("Browser", browser);
			
			List<String> includedGroups = TestContext.getCurrentXmlTest().getIncludedGroups();
			if (includedGroups != null && !includedGroups.isEmpty()) {
				extent.setSystemInfo("Groups", includedGroups.toString());
			}
		}
	}
	
	public void onTestSuccess(ITestResult result) {
		test =extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());//to display group in report
		test.log(Status.PASS,result.getName()+"got successfully excuted");
		}
	
	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		
		test.log(Status.FAIL, result.getName()+"got failed");
		test.log(Status.INFO, result.getThrowable());
		
		try {
			String imgPath= new baseClass().captureScreen(result.getName());
			File f=new File(imgPath);
			// Use a path relative to the reports folder so the HTML report can find the image when opened.
			// reports/ is where the HTML is written, screenshots/ is a sibling directory.
			String relativePath = "../screenshots/" + f.getName();
			// Attach using relative path so the generated HTML references ../screenshots/filename.png
			test.addScreenCaptureFromPath(relativePath);
			// If you prefer absolute path, you can use:
			// test.addScreenCaptureFromPath(imgPath);
			}
		catch(IOException e1) 
		  {
			e1.printStackTrace();
		   }
	}
		
		public void onTestSkipped(ITestResult result) {
			test=extent.createTest(result.getTestClass().getName());
			test.assignCategory(result.getMethod().getGroups());
			test.log(Status.SKIP,result.getName()+"got skipped");
			test.log(Status.INFO,result.getThrowable().getMessage());
	}
	
       public void onFinish(ITestContext testContext) {
	   	extent.flush();
	   String pathOfExtentReport=System.getProperty("user.dir")+"\\reports\\"+repName;
	   File extentReport =new File(pathOfExtentReport);
	   
	   try {
		   Desktop.getDesktop().browse(extentReport.toURI());
		  }catch(IOException e) {
			  e.printStackTrace();
		  }
	   
	   
	  /*  try{
		    URL url= new URL("file:///"+System.getProperty("user.dir")+"\\reports\\"+repName);
		  
		//create the emailmessage 
		ImageHtmlEmail email=new ImageHtmlEmail();
		email.setDataSourceResolver(new DataSourceUrlResolver(url));
		email.setHostName("smtp.googlemail.com");
		email.setSmtpPort(465);
		email.setAuthenticator(new DefaultAuthenticator("babitasutkar100@gmail.com","pasword"));
		email.setSSLOnConnect(true); 
		email.setFrom("babitasutkar100@gmail.com");//Sender 
		email.setSubject("test result" );
		email.setMsg("Please find Attached Reports.....");
		email.addTo("chaitaliasutkar@gmail.com"); //receiver 
		email.attach(url,"extent report","Please check report..."); 
		email.send();//send the email
		}
		catch(Exception e){
		e.printStackTrace();
		
		
       }*/
	}
	

}