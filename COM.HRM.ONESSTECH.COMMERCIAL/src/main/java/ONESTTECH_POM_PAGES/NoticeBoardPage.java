package ONESTTECH_POM_PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NoticeBoardPage {
	WebDriver driver;
	
	//@FindBy(xpath="//a[@href='https://hrm.onesttech.com/dashboard/announcement/notice']")
	@FindBy(xpath="//span[text()='Notice']")
	//@FindBy(xpath="//ul[@class='child-menu-list mm-show mm-collapse']")
	private WebElement noticeLink;

	@FindBy(xpath="//span[text()='Create']")
	private WebElement create;

	@FindBy(xpath="//input[@placeholder='Subject']")
	private WebElement subject;

	@FindBy(xpath="//input[@placeholder='Date']")
	private WebElement date;

	@FindBy(xpath="//select[@name='department_id[]']")
	private WebElement depatment_selection;

	@FindBy(xpath="//textarea[@id='description']")
	private WebElement description;

	@FindBy(xpath="//button[text()='Send']")
	private WebElement sendButton;

	@FindBy(xpath="//div[text()='Notice created successfully']")
	private WebElement confirmationMsg;
	
	public NoticeBoardPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}

	

	public WebDriver getDriver() {
		return driver;
	}



	public WebElement getConfirmationMsg() {
		return confirmationMsg;
	}



	public WebElement getNoticeLink() {
		return noticeLink;
	}


	public void setNoticeLink(WebElement noticeLink) {
		this.noticeLink = noticeLink;
	}


	public WebElement getCreate() {
		return create;
	}


	public void setCreate(WebElement create) {
		this.create = create;
	}


	public WebElement getSubject() {
		return subject;
	}


	public void setSubject(WebElement subject) {
		this.subject = subject;
	}


	public WebElement getDate() {
		return date;
	}


	public void setDate(WebElement date) {
		this.date = date;
	}


	public WebElement getDepatment__selection() {
		return depatment_selection;
	}



	public WebElement getDescription() {
		return description;
	}


	public void setDescription(WebElement description) {
		this.description = description;
	}


	public WebElement getSendButton() {
		return sendButton;
	}


	public void setSendButton(WebElement sendButton) {
		this.sendButton = sendButton;
	}

	
	
	
	
}
