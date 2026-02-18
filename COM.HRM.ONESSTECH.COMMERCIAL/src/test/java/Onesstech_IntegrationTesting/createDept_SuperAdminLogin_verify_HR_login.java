package Onesstech_IntegrationTesting;

import java.io.IOException;

import org.openqa.selenium.By;

import ONESTTECH_BASECLASS.Baseclass;
import ONESTTECH_POM_PAGES.DepartmentPage;
import ONESTTECH_POM_PAGES.HomePage;
import ONESTTECH_POM_PAGES.LoginPage;
import ONESTTECH_POM_PAGES.superAdminPage;

public class createDept_SuperAdminLogin_verify_HR_login extends Baseclass {

	
	public void createDept_SuperAdminLogin_verify_HR_login_Test() throws IOException
	{
		
		HomePage h = new HomePage(driver);
		h.getCompanyDashBoardDropdown().click();
		h.getMyDashBoardDropdown().click();
		
		h.getEmployee().click();
		
		//Department page
		DepartmentPage deptP=new DepartmentPage(driver);
		deptP.getDepartment().click();
		deptP.getCreate().click();
		
		String deptName = elib.getDataFromXL("Sheet1", 1, 4)+jlib.getRandomNumber();
		deptP.getDeptName().sendKeys(deptName);
		deptP.getSave().click();
		String departmentMsg = deptP.getConfirMsg().getText();
		System.out.println("DEPARTMENT confirmation message:::::"+departmentMsg);
		String expectedVal = "Department store successfully";
		
		superAdminPage sp=new superAdminPage(driver);
		sp.getSuperAdmin().click();
		sp.getLogout().click();
		
		String username = flib.readDataFromProperties("username");
		String password = flib.readDataFromProperties("password");
		
		
		//HR login
		
		LoginPage l=new LoginPage(driver);
		l.getUsername().sendKeys(username);
		l.getPassword().sendKeys(password);
		l.gethR_Login().click();
		HomePage hh = new HomePage(driver);
		hh.getCompanyDashBoardDropdown().click();
		hh.getMyDashBoardDropdown().click();
		
		hh.getEmployee().click();
		
		//Department page
		DepartmentPage dept1=new DepartmentPage(driver);
		dept1.getsearch().sendKeys(deptName);
		driver.findElement(By.xpath("(//div[@class='check-box']/descendant::input[@name='column_id[]'])[1]")).click();
		driver.findElement(By.xpath("//button[@class='btn-dropdown show']")).click();
		driver.findElement(By.xpath("//a[@class='dropdown-item']/descendant::i[@class='fa-solid fa-eye']")).click();
		
	}
}
