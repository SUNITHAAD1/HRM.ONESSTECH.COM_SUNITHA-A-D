package ONESTTECH_WEBDRIVERUTILITY;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

public class UtilityClassObject {
	
	
	public static ThreadLocal<ExtentTest>  stest=new ThreadLocal<ExtentTest>();
	
	public static ThreadLocal<WebDriver>  sdriver=new ThreadLocal<WebDriver>();

	public static ThreadLocal<ExtentTest> getTest() {
		return stest;
	}

	public static ThreadLocal<WebDriver> getDriver() {
		return sdriver;
	}

	public static void setTest(ThreadLocal<ExtentTest> test) {
		UtilityClassObject.stest = test;
	}

	public static void setDriver(ThreadLocal<WebDriver> driver) {
		UtilityClassObject.sdriver = driver;
	}

	
	
	
	
	
}
