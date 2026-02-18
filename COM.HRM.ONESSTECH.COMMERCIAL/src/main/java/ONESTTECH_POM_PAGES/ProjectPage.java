package ONESTTECH_POM_PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectPage {

	@FindBy(xpath="//a[@href='https://hrm.onesttech.com/admin/project']")
	private WebElement projectsLink;
	
	@FindBy(xpath="//a[@href='https://hrm.onesttech.com/admin/project/create']")
	private WebElement project_create;
	
	@FindBy(xpath="//input[@placeholder='Name']")
	private WebElement project_name;
	

	@FindBy(xpath="//select[@name='client_id']")
	private WebElement many_clients;
	
	
	@FindBy(xpath="//input[@name='progress']")
	private WebElement progressbar;
	
	@FindBy(xpath="//select[@name='billing_type']")
	private WebElement billintType;
	
	@FindBy(xpath="//input[@placeholder='Enter Total Rate']")
	private WebElement totalRate;
	
	@FindBy(xpath="//input[@placeholder='Estimated Hours']")
	private WebElement estimatedHours;
	
	@FindBy(xpath="//select[@name='user_ids[]']")
	private WebElement selectMember_Emp;
	
	@FindBy(xpath="//input[@name='start_date']")
	private WebElement startdate;
	
	@FindBy(xpath="//input[@name='end_date']")
	private WebElement enddate;
	
	@FindBy(xpath="//select[@name='priority']")
	private WebElement priority;
	
	@FindBy(xpath="//button[text()='Save']")
	private WebElement saveProject;
	
	@FindBy(xpath="//div[text()='Project created successfully']")
	private WebElement confimationMsg;
	
	public ProjectPage(WebDriver driver)
	{	
		PageFactory.initElements(driver, this);
	}


	public WebElement getConfimationMsg() {
		return confimationMsg;
	}

	

	public WebElement getPriority() {
		return priority;
	}




	public WebElement getSaveProject() {
		return saveProject;
	}




	public WebElement getProjectsLink() {
		return projectsLink;
	}


	public WebElement getProject_create() {
		return project_create;
	}


	public WebElement getProject_name() {
		return project_name;
	}


	public WebElement getMany_clients() {
		return many_clients;
	}


	public WebElement getProgressbar() {
		return progressbar;
	}


	public WebElement getBillintType() {
		return billintType;
	}


	public WebElement getTotalRate() {
		return totalRate;
	}


	public WebElement getEstimatedHours() {
		return estimatedHours;
	}


	public WebElement getSelectMember_Emp() {
		return selectMember_Emp;
	}


	public WebElement getStartdate() {
		return startdate;
	}


	public WebElement getEnddate() {
		return enddate;
	}
	
		
	
	
	
}
