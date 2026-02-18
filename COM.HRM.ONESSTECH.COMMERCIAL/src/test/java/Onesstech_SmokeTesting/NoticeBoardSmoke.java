package Onesstech_SmokeTesting;

import org.jspecify.annotations.Nullable;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import ONESTTECH_BASECLASS.Baseclass;
import ONESTTECH_POM_PAGES.HomePage;

@Listeners(ONESTTECH_LISTENER_IMPLEMENTATION.ListenerImpl.class)
public class NoticeBoardSmoke extends Baseclass{

	@Test(groups="SmokeTest")
	public void noticeBoardClick_Test() throws InterruptedException
	{
		HomePage h=new HomePage(driver);
		h.getCompanyDashBoardDropdown().click();
		h.getMyDashBoardDropdown().click();
		Thread.sleep(2000);
		h.getNoticeBoard().click();
		//test.log(Status.INFO, "ENTERED TO NOTICEBOARD MODULE");
		String expectedURL = "https://hrm.onesttech.com/dashboard";
		String actURL = driver.getCurrentUrl();
		Assert.assertEquals(expectedURL, actURL);
		
	}
	
}
