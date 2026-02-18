package ONESTTECH_POM_PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RolesPage {

	@FindBy(xpath="//a[@href='https://hrm.onesttech.com/hrm/roles']")
	private WebElement roles_Link;
	
	@FindBy(xpath="//span[text()='Create']")
	private WebElement create;
	
	@FindBy(xpath="//input[@placeholder='Name']")
	private WebElement role_name;
	
	@FindBy(xpath="//select[@name='upper_roles[]']")
	private WebElement upper_role;
	
	@FindBy(xpath="//button[text()='Save']")
	private WebElement saveRole;
	
	@FindBy(xpath="//h2[@id='swal2-title']")
	private WebElement confimationMsg;
	
	
	public RolesPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}


	public WebElement getRoles_Link() {
		return roles_Link;
	}


	public WebElement getCreate() {
		return create;
	}


	public WebElement getRole_name() {
		return role_name;
	}


	public WebElement getUpper_role() {
		return upper_role;
	}


	public WebElement getSaveRole() {
		return saveRole;
	}


	public WebElement getConfimationMsg() {
		return confimationMsg;
	}
	
	
	
	
}
