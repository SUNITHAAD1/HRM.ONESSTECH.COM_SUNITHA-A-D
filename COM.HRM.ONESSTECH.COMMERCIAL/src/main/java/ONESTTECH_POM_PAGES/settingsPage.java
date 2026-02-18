package ONESTTECH_POM_PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class settingsPage {

	

	@FindBy(xpath="//a[@href='https://hrm.onesttech.com/dashboard/profile/settings']")
	private WebElement settings;
	
	

	public settingsPage(WebDriver driver)
	{	
		PageFactory.initElements(driver, this);
	}

	
}
