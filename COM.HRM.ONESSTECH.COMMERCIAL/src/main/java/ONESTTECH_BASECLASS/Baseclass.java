package ONESTTECH_BASECLASS;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import ONESTTECH_FILEUTILITY.ExcelUtility;
import ONESTTECH_FILEUTILITY.FileUtility;
import ONESTTECH_JAVAUTILITY.JavaUtility;
import ONESTTECH_POM_PAGES.HomePage;
import ONESTTECH_POM_PAGES.LoginPage;
import ONESTTECH_WEBDRIVERUTILITY.UtilityClassObject;
import ONESTTECH_WEBDRIVERUTILITY.WebDriverUtility;

@Listeners(ONESTTECH_LISTENER_IMPLEMENTATION.ListenerImpl.class)

public class Baseclass {
	
	public WebDriver driver;
	public static WebDriver sdriver;
	
	public FileUtility flib= new FileUtility();
	public ExcelUtility elib=new ExcelUtility();
	public JavaUtility jlib=new JavaUtility();
	public UtilityClassObject ulib =new UtilityClassObject();
	public WebDriverUtility wlib=new WebDriverUtility();
	
	@BeforeSuite(groups={"SmokeTest","RegressionTest"})
	public void beforeSuiteLevel()
	{
	}
	
	@BeforeTest(groups={"SmokeTest","RegressionTest","RegionalRegressionTest"})
	public void beforeTestLevel()
	{
	}
	@BeforeClass(groups={"SmokeTest","RegressionTest","RegionalRegressionTest"})
	public void beforeClassLevel() throws InterruptedException, IOException
	{
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		driver = new ChromeDriver(opt);
		sdriver=driver;
		driver.manage().window().maximize();

		String url = flib.readDataFromProperties("url");
		String username = flib.readDataFromProperties("username");
		String password = flib.readDataFromProperties("password");
		driver.get(url);
		wlib.waitForpageToLoad(driver);
		Thread.sleep(2000);
		
		LoginPage l=new LoginPage(driver);
		l.getUsername().sendKeys(username);
		l.getPassword().sendKeys(password);
		l.getSubmitButton().click();
	
		
		/*
		  String Loginmsg = l.getConfirmationMsg().getText();
		  System.out.println("Login confirmation message:::::"+Loginmsg); String
		  expectVal = "Login successfully"; //Assert.assertEquals(Loginmsg, expectVal);
		 */

		 
	}
	
	@BeforeMethod(groups={"SmokeTest","RegressionTest","RegionalRegressionTest"})
	public void setup()
	{
	}
	
	@AfterMethod(groups={"SmokeTest","RegressionTest","RegionalRegressionTest"})
	public void teardown()
	{	
		driver.quit();
	}

	@AfterClass(groups={"SmokeTest","RegressionTest","RegionalRegressionTest"})
	public void afterclassLevel()
	{	
	}

	@AfterTest(groups={"SmokeTest","RegressionTest","RegionalRegressionTest"})
	public void afterTestLevel()
	{	
	}
	
	@AfterSuite
	public void afterSuiteLevel()
	{
	}
	
}
