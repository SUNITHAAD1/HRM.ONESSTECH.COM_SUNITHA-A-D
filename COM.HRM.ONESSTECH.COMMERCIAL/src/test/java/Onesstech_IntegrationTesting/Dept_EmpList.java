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
@Listeners(ONESTTECH_LISTENER_IMPLEMENTATION.ListenerImpl.class)
public class Dept_EmpList extends Baseclass {

	@Test(groups="RegressionTest")
	public void depatment_in_newlyCreaing_EmpTest() throws IOException, InterruptedException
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
		//Assert.assertEquals(departmentMsg, expectedVal);
		Thread.sleep(3000);
		driver.navigate().back();
		
		//creating new employee
		EmployeePage e=new EmployeePage(driver);
		
		e.getEmployees().click();
		e.getCreate().click();
		e.getName().sendKeys(elib.getDataFromXL("Sheet1", 1, 0)+jlib.getRandomNumber());
		e.getEmail().sendKeys(elib.getDataFromXL("Sheet1", 1, 1)+jlib.getRandomNumber()+elib.getDataFromXL("Sheet1", 1, 2));
		e.getPhone().sendKeys(elib.getDataFromXL("Sheet1", 1, 3)+jlib.getRandomNumber());
		e.getOfficial_Setup().click();
		e.getEmp_id().sendKeys(elib.getDataFromXL("Sheet1", 1, 4)+jlib.getRandomNumber());
		
		Actions act=new Actions(driver);
		WebElement join_date = e.getJoin_date();
		act.doubleClick(join_date).sendKeys("14-02-2026").perform();
		e.getDept_choose().click();
		e.getDept_exacttt_error().click();
		// selecting--  driver.findElement(By.xpath("//span[@class='select2-results']//li[contains(text(),'Management')]")).click();
		
		wlib.selectByValue(e.getDesi_choose(),"39");
		wlib.selectByValue(e.getDuty_schedule(),"3");
		wlib.selectByValue(e.getRole_choose(),"4");
		
		WebElement password = e.getPassword();
		password.clear();
		password.sendKeys(elib.getDataFromXL("Sheet1", 1, 8));
		e.getWeekend_holiday_Link().click();
		System.out.println("---Official setup link about to click");
		WebElement ele = driver.findElement(By.xpath("//div[@class='card-footer text-end']/descendant::button[@id='next_button']"));
		wlib.moveToElement(driver, ele);
		e.getSave_emp().click();
		
 
		driver.get("https://hrm.onesttech.com/dashboard/user"); // Verify Employee under department
		
		driver.findElement(By.xpath("//select[@name='department']")).sendKeys(deptName);
		WebElement empRecord = driver.findElement(By.xpath("//*[contains(text(),'Dept Employee')]"));
		Assert.assertTrue(empRecord.isDisplayed());
		
}
	
}
