package ONESTTECH_POM_PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NotificationsPage {

	
	@FindBy(xpath="//span[@data-bs-title='Notification']")
	private WebElement notificationBell;

	
	
	@FindBy(xpath="//a[contains(text(),'See All Notifications')]")
	private WebElement see_All_Notifications;
/*
	@FindBy(xpath="")
	private WebElement ;
*/
	@FindBy(xpath="//div[@class='dropdown dropdown-action']/descendant::button")
	private WebElement action_Button;

	@FindBy(xpath="//a[@class='dropdown-item']/descendant::i[@class='fa-solid fa-eye']")
	private WebElement seen;

	@FindBy(xpath="//div[@class='swal2-actions']//button[text()='Yes']")
	private WebElement MarkAsSeen_______yes;

	@FindBy(xpath="//div[@class='swal2-actions']//button[text()='No']")
	private WebElement MarkAsSeen_______no;
	
	@FindBy(xpath="//div[@class='swal2-actions']//button[text()='Cancel']")
	private WebElement MarkAsSeen_______cancel;
	

	@FindBy(xpath="//a[@class='dropdown-item']/descendant::i[@class='fa-solid fa-trash-can']")
	private WebElement delete;
	

	@FindBy(xpath="//div[@class='swal2-actions']/button[text()='Yes, delete them']")
	private WebElement delete_________Yes_delete_them;
	

	@FindBy(xpath="//div[@class='swal2-actions']/button[text()='No']")
	private WebElement delete________no;
	
	@FindBy(xpath="//div[@class='swal2-actions']/button[text()='Cancel']")
	private WebElement delete________cancel;

	@FindBy(xpath="(//a[@class='dropdown-item topbar-dropdown-item d-flex align-items-start']/descendant::h6[@class='notification'])[2]")
	private WebElement notice_firstOne;

	
	public void NotificationsPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}


	public WebElement getNotificationBell() {
		return notificationBell;
	}


	public WebElement getSee_All_Notifications() {
		return see_All_Notifications;
	}


	public WebElement getAction_Button() {
		return action_Button;
	}


	public WebElement getSeen() {
		return seen;
	}


	public WebElement getMarkAsSeen_______yes() {
		return MarkAsSeen_______yes;
	}


	public WebElement getMarkAsSeen_______no() {
		return MarkAsSeen_______no;
	}


	public WebElement getMarkAsSeen_______cancel() {
		return MarkAsSeen_______cancel;
	}


	public WebElement getDelete() {
		return delete;
	}


	public WebElement getDelete_________Yes_delete_them() {
		return delete_________Yes_delete_them;
	}


	public WebElement getDelete________no() {
		return delete________no;
	}


	public WebElement getDelete________cancel() {
		return delete________cancel;
	}


	public WebElement getNotice_firstOne() {
		return notice_firstOne;
	}

	
}
