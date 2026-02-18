package Onesstech_SmokeTesting;

import org.jspecify.annotations.Nullable;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import ONESTTECH_BASECLASS.Baseclass;
import ONESTTECH_POM_PAGES.HomePage;
@Listeners(ONESTTECH_LISTENER_IMPLEMENTATION.ListenerImpl.class)
public class PayrollSmokeTest extends Baseclass {
	
	@Test(groups="SmokeTest")
	public void payRollClick_Test() throws InterruptedException
	{
		HomePage h=new HomePage(driver);
		h.getCompanyDashBoardDropdown().click();
		h.getMyDashBoardDropdown().click();
		Thread.sleep(2000);
		h.getPayroll().click();
		String expected_Title = "Demo inc - Dashboard";
		String actual_title = driver.getTitle();
		Assert.assertEquals(actual_title,expected_Title);
	}
	
	
}
