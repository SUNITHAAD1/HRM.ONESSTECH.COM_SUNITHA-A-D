package Onesttech_System_Testing;


import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ONESTTECH_BASECLASS.Baseclass;
import ONESTTECH_POM_PAGES.HomePage;
import ONESTTECH_POM_PAGES.NoticeBoardPage;
import ONESTTECH_POM_PAGES.NotificationsPage;
@Listeners(ONESTTECH_LISTENER_IMPLEMENTATION.ListenerImpl.class)
public class NoticeBoard_display_verificationTest extends Baseclass {

	@Test
	public void NoticeBoard_display_verification1Test() throws InterruptedException, IOException
	{
		HomePage h = new HomePage(driver);
		h.getCompanyDashBoardDropdown().click();
		h.getMyDashBoardDropdown().click();
		Thread.sleep(2000); 
		h.getNoticeBoard().click();

		//Notice creation
		String notice = elib.getDataFromXL("NoticeBoard", 1, 0);
		String noticedate = elib.getDataFromXL("NoticeBoard", 1, 1);
		String noticesub = elib.getDataFromXL("NoticeBoard", 1, 2);
		Thread.sleep(1000);
		
		NoticeBoardPage nbp=new NoticeBoardPage(driver);
		nbp.getNoticeLink().click();
		nbp.getCreate().click();
		nbp.getSubject().sendKeys(notice);
		nbp.getDate().sendKeys("15-03-2026");
		wlib.selectByIndex(nbp.getDepatment__selection(), 2);
		nbp.getDescription().sendKeys(noticesub);
		nbp.getSendButton().click();
		String expectedVal="Notice created successfully";
		Thread.sleep(1000);
		String noticeCreatedMsg = nbp.getConfirmationMsg().getText();
		Assert.assertEquals(noticeCreatedMsg, expectedVal);
		
		NotificationsPage notip=new NotificationsPage();
		notip.getNotificationBell().click();
		notip.getSee_All_Notifications().click();
		
		driver.findElement(By.xpath("(//div[@class='check-box']//input[contains(@id,'column_')])[1]")).click();
		notip.getAction_Button().click();
		notip.getSeen().click();
		notip.getMarkAsSeen_______yes().click();
		driver.getTitle();
		System.out.println("Notification page url :"+driver.getCurrentUrl());
		System.out.println("Notification Messgae   "+notip.getNotice_firstOne().getText());
		
		
			 
		 
		 
		
		
		
	}
}
