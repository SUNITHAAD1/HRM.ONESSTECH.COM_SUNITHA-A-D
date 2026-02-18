package ONESTTECH_POM_PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class superAdminPage {

	

	@FindBy(xpath="//b[text()='Mr Super Admin']")
	private WebElement superAdmin;
	
	
	@FindBy(xpath="//span[text()='My Profile']")
	private WebElement myProfile;
	
	@FindBy(xpath="//span[text()='Notification']")
	private WebElement notification;
	
	@FindBy(xpath="//a[@href='https://hrm.onesttech.com/dashboard/profile/settings']")
	private WebElement settings;
	
	@FindAll({
	@FindBy(xpath="//a[@href='https://hrm.onesttech.com/dashboard/logout']"),
	@FindBy(xpath="//span[text()='Logout']")
	})
	private WebElement logout;

	@FindBy(xpath="//h6[text()='HR']")
	private WebElement HR;
	
	public superAdminPage(WebDriver driver)
	{	
		PageFactory.initElements(driver, this);
	}

	public WebElement getHR() {
		return HR;
	}

	
	public WebElement getSuperAdmin() {
		return superAdmin;
	}


	public WebElement getMyProfile() {
		return myProfile;
	}


	public WebElement getNotification() {
		return notification;
	}


	public WebElement getSettings() {
		return settings;
	}


	public WebElement getLogout() {
		return logout;
	}
	
	
	
	
}
