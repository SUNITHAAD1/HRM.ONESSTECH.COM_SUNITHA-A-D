package ONESTTECH_POM_PAGES;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	@FindAll({
		@FindBy(xpath="//div[@class='dropdown card-button']"),
		@FindBy(id="revenueBtn")
		
	})
	private WebElement companyDashBoardDropdown;
	
	@FindBy(xpath="//a[text()='My Dashboard']")
	private WebElement myDashBoardDropdown;
	
	@FindBy(xpath="//span[contains(text(),'Employee')]")
	private WebElement Employee;
	
	@FindBy(xpath="//span[text()='Notice Board']")
	private WebElement noticeBoard;
	@FindBy(xpath="//span[contains(text(),'Attendance')]")
	private WebElement attendance;
	@FindBy(xpath="//span[text()='Payroll']")
	private WebElement payroll;
	@FindBy(xpath="//span[text()='Communications']")
	private WebElement communication;
	
	@FindBy(xpath="//span[text()='Office Works']")
	private WebElement officeWork;

	
	
	public HomePage(WebDriver driver)
	{	
		PageFactory.initElements(driver, this);
	}

	
	
	public WebElement getCompanyDashBoardDropdown() {
		return companyDashBoardDropdown;
	}



	public WebElement getMyDashBoardDropdown() {
		return myDashBoardDropdown;
	}



	public WebElement getOfficeWork() {
		return officeWork;
	}


	public void setOfficeWork(WebElement officeWork) {
		this.officeWork = officeWork;
	}



	public void setNoticeBoard(WebElement noticeBoard) {
		this.noticeBoard = noticeBoard;
	}


	public void setAttendance(WebElement attendance) {
		this.attendance = attendance;
	}


	public void setPayroll(WebElement payroll) {
		this.payroll = payroll;
	}


	public void setCommunication(WebElement communication) {
		this.communication = communication;
	}


	public WebElement getEmployee() {
		return Employee;
	}


	public void setEmployee(WebElement employee) {
		Employee = employee;
	}


	public WebElement getNoticeBoard() {
		return noticeBoard;
	}
	
	
	public WebElement getAttendance() {
		return attendance;
	}

	public WebElement getPayroll() {
		return payroll;
	}

	public WebElement getCommunication() {
		return communication;
	}
	

	
	
	
}
