package Onesstech_SmokeTesting;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import ONESTTECH_BASECLASS.Baseclass;
import ONESTTECH_POM_PAGES.HomePage;
@Listeners(ONESTTECH_LISTENER_IMPLEMENTATION.ListenerImpl.class)
public class AttendanceTest extends Baseclass {

	@Test(groups="SmokeTest")
	public void attendanceClick_Test() throws InterruptedException
	{
		HomePage h=new HomePage(driver);
		h.getCompanyDashBoardDropdown().click();
		h.getMyDashBoardDropdown().click();
		Thread.sleep(1000);
		h.getAttendance().click();
		
		//test.log(Status.INFO, "Attendance Module clicked successfully");
		String expected_Title = "Demo inc - Dashboard";
		String actual_title = driver.getTitle();
		Assert.assertEquals(actual_title,expected_Title);
	
	}
	
}
