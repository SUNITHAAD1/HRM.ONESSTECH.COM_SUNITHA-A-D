package Onesstech_IntegrationTesting;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import ONESTTECH_BASECLASS.Baseclass;
import ONESTTECH_POM_PAGES.DepartmentPage;
import ONESTTECH_POM_PAGES.EmployeePage;
import ONESTTECH_POM_PAGES.HomePage;
import ONESTTECH_POM_PAGES.RolesPage;
@Listeners(ONESTTECH_LISTENER_IMPLEMENTATION.ListenerImpl.class)
public class Roles_EmpList extends Baseclass {
	
		@Test(groups="RegressionTest")
		public void roles_in_newlyCreaing_EmpTest() throws IOException, InterruptedException
		{

			HomePage h = new HomePage(driver);
			h.getCompanyDashBoardDropdown().click();
			h.getMyDashBoardDropdown().click();
			h.getEmployee().click();

			String rolesName = elib.getDataFromXL("Sheet1", 1, 6) + jlib.getRandomNumber();
			System.out.println("Roles Name          :"+rolesName);
			RolesPage r = new RolesPage(driver);
			r.getRoles_Link().click();
			r.getCreate().click();
			r.getRole_name().sendKeys(rolesName);

			WebElement upperRoles = r.getUpper_role();
			wlib.selectByValue(upperRoles, "2");
			r.getSaveRole().click();
			String rolesMsg = r.getConfimationMsg().getText();
			System.out.println("ROLE confirmation message:::::" + rolesMsg);
			String expectVal = "Role deleted successfully"; // confirmation msg like this
			//Assert.assertEquals(rolesMsg, expectVal);
			
			
			
			String empName = elib.getDataFromXL("Sheet1", 1, 0)+jlib.getRandomNumber();
			String empMail=elib.getDataFromXL("Sheet1", 1, 1)+jlib.getRandomNumber()+elib.getDataFromXL("Sheet1", 1, 2);
			String phone = elib.getDataFromXL("Sheet1", 1, 3)+jlib.getRandomNumber();
			String empId = elib.getDataFromXL("Sheet1", 1, 4)+jlib.getRandomNumber();
			//creating new employee
			EmployeePage e=new EmployeePage(driver);
			
			e.getEmployees().click();
			e.getCreate().click();
			e.getName().sendKeys(empName);
			e.getEmail().sendKeys(empMail);
			e.getPhone().sendKeys(phone);
			e.getOfficial_Setup().click();
			e.getEmp_id().sendKeys(empId);
			
			Actions act=new Actions(driver);
			WebElement join_date = e.getJoin_date();
			act.doubleClick(join_date).sendKeys("14-02-2026").perform();
			e.getDept_choose().click();
			e.getDept_exacttt_error().click();
			wlib.selectByValue(e.getDesi_choose(), "39");
			wlib.selectByValue(e.getDuty_schedule(), "3");
			
			/*
			WebElement allRoles = e.getRole_choose();
			Select sel_roles= new Select(allRoles);
			sel_roles.selectByVisibleText(rolesMsg);
			*/
			driver.navigate().refresh();
			Thread.sleep(5000);
			driver.findElement(By.xpath("//select[@name='role_id']/following-sibling::span/descendant::span[@class='select2-selection__rendered']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[contains(text(),'"+rolesName+"')]")).click();
			
			
			
			
			WebElement password = e.getPassword();
			password.clear();
			password.sendKeys(elib.getDataFromXL("Sheet1", 1, 8));
			driver.findElement(By.xpath("//button[@id='next_button']")).click();
			
			//e.getWeekend_holiday_Link().click();
		//	driver.findElement(By.xpath("//div[@class='card-footer text-end']/descendant::button[@id='next_button']")).click();
			e.getSave_emp().click();


		
	
		
		
	}
	

}
