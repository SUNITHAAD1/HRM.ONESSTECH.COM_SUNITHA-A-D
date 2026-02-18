package Onesstech_SmokeTesting;

import org.jspecify.annotations.Nullable;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import ONESTTECH_BASECLASS.Baseclass;
import ONESTTECH_LISTENER_IMPLEMENTATION.ListenerImpl;
import ONESTTECH_POM_PAGES.HomePage;

@Listeners(ONESTTECH_LISTENER_IMPLEMENTATION.ListenerImpl.class)
public class DashboardClick_Test extends Baseclass {

	
	@Test(groups="SmokeTest")
	public void dashboardClick_Test() throws InterruptedException
	{	
		HomePage h=new HomePage(driver);
		h.getCompanyDashBoardDropdown().click();
		String actTitle = "Demo inc - Dashboard";
		h.getMyDashBoardDropdown().click();
		String expected_Title = "Demo inc - Dashboard";
		String actual_title = driver.getTitle();
		Assert.assertEquals(actual_title,expected_Title);
	
	}
	
}
