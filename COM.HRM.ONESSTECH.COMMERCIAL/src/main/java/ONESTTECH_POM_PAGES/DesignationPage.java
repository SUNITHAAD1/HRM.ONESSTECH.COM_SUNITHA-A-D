package ONESTTECH_POM_PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DesignationPage {

	@FindBy(xpath="//a[@href='https://hrm.onesttech.com/hrm/designation']")
	private WebElement designation_Link;
	
	@FindBy(xpath="//span[text()='Create']")
	private WebElement create;
	@FindBy(xpath="//input[@placeholder='Title']")
	private WebElement designation_name;
	@FindBy(xpath="//button[text()='Save']")
	private WebElement save_designation;
	@FindBy(xpath="//h2[@id='swal2-title']")
	private WebElement confirmationMsg;
	
	public DesignationPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getDesignation_Link() {
		return designation_Link;
	}

	public WebElement getCreate() {
		return create;
	}

	public WebElement getDesignation_name() {
		return designation_name;
	}

	public WebElement getSave_designation() {
		return save_designation;
	}

	public WebElement getConfirmationMsg() {
		return confirmationMsg;
	}
	
	
}
