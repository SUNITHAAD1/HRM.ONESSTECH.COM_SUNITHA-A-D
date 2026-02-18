package ONESTTECH_POM_PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ClientPage {

	@FindBy(xpath="//a[@href='https://hrm.onesttech.com/admin/client']")
	private WebElement clientsLink;
	
	@FindBy(xpath="//a[@href='https://hrm.onesttech.com/admin/client/create']")
	private WebElement client_createButton;
	
	@FindBy(xpath="//input[@placeholder='Name']")
	private WebElement clientName;
	
	@FindBy(xpath="//input[@placeholder='Email']")
	private WebElement emailid;
	
	@FindBy(xpath="//input[@placeholder='Phone']")
	private WebElement phone;
	
	@FindBy(xpath="//input[@placeholder='Website']")
	private WebElement website;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement client_submit_Button;
	
	@FindBy(xpath="//div[text()='Client created successfully']")
	private WebElement client_savedMsg;
	
	
	
	public ClientPage(WebDriver driver)
	{	
		PageFactory.initElements(driver, this);
	}

	
	

	public WebElement getClient_savedMsg() {
		return client_savedMsg;
	}




	public WebElement getClientsLink() {
		return clientsLink;
	}


	public WebElement getClient_createButton() {
		return client_createButton;
	}


	public WebElement getClientName() {
		return clientName;
	}


	public WebElement getEmailid() {
		return emailid;
	}


	public WebElement getPhone() {
		return phone;
	}


	public WebElement getWebsite() {
		return website;
	}


	public WebElement getClient_submit_Button() {
		return client_submit_Button;
	}

	
}
