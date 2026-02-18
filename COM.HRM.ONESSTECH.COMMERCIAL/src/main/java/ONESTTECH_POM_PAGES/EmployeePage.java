package ONESTTECH_POM_PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EmployeePage {

	
	WebDriver driver;
	
	@FindBy(xpath="//a[@href='https://hrm.onesttech.com/dashboard/user']")
	private WebElement employees;

	@FindBy(xpath="//i[@class='fa-solid fa-plus']")
	private WebElement create;

	@FindBy(xpath="//input[@placeholder='Name']")
	private WebElement name;

	@FindBy(xpath="//input[@placeholder='Email']")
	private WebElement email;

	@FindBy(xpath="//input[@placeholder='Phone']")
	private WebElement phone;

	@FindBy(xpath="//a[text()='Official Setup']")
	private WebElement official_Setup;

	@FindBy(name="employee_id")
	private WebElement emp_id;

	@FindBy(xpath="//input[@name='joining_date']")
	private WebElement join_date;
	
	@FindBy(xpath="//select[@name='department_id']/following-sibling::span//span[text()='Choose One']")
	private WebElement dept_choose;
	
	@FindBy(xpath="//span[@class='select2-results']//li[contains(text(),'Management')]")
	private WebElement dept_exacttt_error;
	
	@FindBy(name="designation_id")
	private WebElement desi_choose;
	
	@FindBy(name="duty_schedule_id")
	private WebElement duty_schedule;
	
	@FindBy(name="role_id")
	private WebElement role_choose;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	private WebElement password;
	
	@FindBy(xpath="//a[text()='Weekend & Holiday']")
	private WebElement weekend_holiday_Link;
	
	@FindBy(xpath="//button[text()='Submit']")
	private WebElement save_emp;
	
	
	public EmployeePage(WebDriver driver)
	{	this.driver=driver;
		PageFactory.initElements(driver,this);
	}


	public WebElement getEmployees() {
		return employees;
	}


	public WebElement getCreate() {
		return create;
	}


	public WebElement getName() {
		return name;
	}


	public WebElement getEmail() {
		return email;
	}


	public WebElement getPhone() {
		return phone;
	}


	public WebElement getOfficial_Setup() {
		return official_Setup;
	}


	public WebElement getEmp_id() {
		return emp_id;
	}


	public WebElement getJoin_date() {
		return join_date;
	}


	public WebElement getDept_choose() {
		return dept_choose;
	}


	public WebElement getDept_exacttt_error() {
		return dept_exacttt_error;
	}


	public WebElement getDesi_choose() {
		return desi_choose;
	}


	public WebElement getDuty_schedule() {
		return duty_schedule;
	}


	public WebElement getRole_choose() {
		return role_choose;
	}


	public WebElement getPassword() {
		return password;
	}


	public WebElement getWeekend_holiday_Link() {
		return weekend_holiday_Link;
	}


	public WebElement getSave_emp() {
		return save_emp;
	}


	
	
	
}
