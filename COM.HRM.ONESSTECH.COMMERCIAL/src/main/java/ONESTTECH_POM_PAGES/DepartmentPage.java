package ONESTTECH_POM_PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DepartmentPage {
	

	@FindBy(xpath="//a[@href='https://hrm.onesttech.com/hrm/department']")
	private WebElement department;
	
	@FindBy(xpath="//span[text()='Create']")
	private WebElement create;
	
	@FindBy(xpath="//input[@placeholder='Title']")
	private WebElement deptName;
	
	@FindBy(xpath="//button[text()='Save']")
	private WebElement save;
	
	@FindBy(xpath="//h2[@id='swal2-title']")
	private WebElement confirMsg;
	
	@FindBy(xpath="//input[@placeholder='Search']")
	private WebElement search;
	
	
	
	public DepartmentPage(WebDriver driver)
	{	
		PageFactory.initElements(driver, this);
	}

	public WebElement getsearch() {
		return search;
	}

	public WebElement getDepartment() {
		return department;
	}

	public WebElement getCreate() {
		return create;
	}

	public WebElement getDeptName() {
		return deptName;
	}

	public WebElement getSave() {
		return save;
	}

	public WebElement getConfirMsg() {
		return confirMsg;
	}
	
	


}
