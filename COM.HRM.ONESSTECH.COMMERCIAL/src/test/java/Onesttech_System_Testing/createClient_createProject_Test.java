package Onesttech_System_Testing;

import org.testng.annotations.Test;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ONESTTECH_BASECLASS.Baseclass;
import ONESTTECH_POM_PAGES.ClientPage;
import ONESTTECH_POM_PAGES.HomePage;
import ONESTTECH_POM_PAGES.ProjectPage;
@Listeners(ONESTTECH_LISTENER_IMPLEMENTATION.ListenerImpl.class)
public class createClient_createProject_Test extends Baseclass{
	
	@Test
	public void  createClient_createProject_saveTest() throws InterruptedException, IOException
	{
		HomePage h = new HomePage(driver);
		h.getCompanyDashBoardDropdown().click();
		h.getMyDashBoardDropdown().click();
		Thread.sleep(2000);

		
		
		h.getOfficeWork().click();
		Thread.sleep(2000);
		
		// Client Page

		String client_name = elib.getDataFromXL("client", 1, 0) + jlib.getRandomNumber();
		String mailid = elib.getDataFromXL("client", 1, 1) + jlib.getRandomNumber()
				+ elib.getDataFromXL("client", 1, 2);
		String phone = elib.getDataFromXL("client", 1, 3) + jlib.getRandomNumber();
		String website = elib.getDataFromXL("client", 1, 4) + jlib.getRandomNumber()
				+ elib.getDataFromXL("client", 1, 5);

		ClientPage c = new ClientPage(driver);
		c.getClientsLink().click();
		c.getClient_createButton().click();
		c.getClientName().sendKeys(client_name);
		c.getEmailid().sendKeys(mailid);
		c.getPhone().sendKeys(phone);
		c.getWebsite().sendKeys(website);
		wlib.click_action(driver, c.getClient_submit_Button());

		String clientsMsg = c.getClient_savedMsg().getText();
		String expectval = "Client created successfully";
		// Assert.assertEquals(clientsMsg,expectval);

		// project page

		ProjectPage pp = new ProjectPage(driver);
		pp.getProjectsLink().click();
		pp.getProject_create().click();
		pp.getProject_name().sendKeys(elib.getDataFromXL("project", 1, 0) + jlib.getRandomNumber());

		String cname = elib.getDataFromXL("project", 1, 0);
		String totalRate = elib.getDataFromXL("project", 1, 1);
		String estimated_Hours = elib.getDataFromXL("project", 1, 2);
		String members = elib.getDataFromXL("project", 1, 3);
		String startDate = elib.getDataFromXL("project", 1, 4);
		String endDate = elib.getDataFromXL("project", 1, 5);

		String status_progress = "Not Started";
		String billing_type = "Fixed Rate";

		//wlib.selectBycontainsvisibleText(pp.getMany_clients(), "client");
		//wlib.selectBycontainsvisibleText(pp.getProgressbar(), status_progress);
		//wlib.selectBycontainsvisibleText(pp.getBillintType(), billing_type);
		
		pp.getTotalRate().sendKeys("10000");
		pp.getEstimatedHours().sendKeys("200");
		 
		pp.getSelectMember_Emp().click();
		//wlib.click_action(driver, pp.getSelectMember_Emp());
		wlib.selectByValue(pp.getSelectMember_Emp(), "1"); 
		
		pp.getStartdate().sendKeys(startDate);
		pp.getEnddate().sendKeys(endDate);
		wlib.selectBycontainsvisibleText(pp.getPriority(), "low");
		pp.getSaveProject().click();
		String projectVal = "Project created successfully";
		String actVal = pp.getConfimationMsg().getText();
		Assert.assertEquals(actVal,projectVal);
			

	

	
	}
}
