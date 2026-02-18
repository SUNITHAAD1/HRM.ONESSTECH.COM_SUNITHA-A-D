package Onesstech_SmokeTesting;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ONESTTECH_BASECLASS.Baseclass;
import ONESTTECH_POM_PAGES.HomePage;

@Listeners(ONESTTECH_LISTENER_IMPLEMENTATION.ListenerImpl.class)
public class EmployeeModuleTest extends Baseclass{
	
		
		@Test(groups="SmokeTest")
		public void employeeClick_Test() throws InterruptedException
		{
		    HomePage h=new HomePage(driver);
			h.getCompanyDashBoardDropdown().click();
			h.getMyDashBoardDropdown().click();
			Thread.sleep(2000);
			h.getEmployee().click();
			String expectedURL = "https://hrm.onesttech.com/dashboard";
			String actURL = driver.getCurrentUrl();
			Assert.assertEquals(expectedURL, actURL);
			
		}
			
}
