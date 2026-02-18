package ONESTTECH_POM_PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindAll({
	@FindBy(xpath="//input[@id='username']"),
	@FindBy(xpath="//div[@class='custom-input-field login__field']"),
	@FindBy(xpath="//input[@placeholder='Enter email']")
	})
	private WebElement username;
	
	
	@FindAll({
	@FindBy(xpath="//input[@placeholder='Enter password']"),
	@FindBy(xpath="//input[@id='passwordLoginInput']"),
	@FindBy(xpath="//div[@class='custom-input-field password-input login__field']")
	})
	private WebElement password;
	
	@FindAll({
	@FindBy(xpath="//button[contains(text(),'Sign In')]"),
	@FindBy(xpath="//button[@type='submit']")
	})
	private WebElement SubmitButton;
	
	
	@FindBy(xpath="//button[contains(text(),'Mr Super Admin')]")
	private WebElement mrSuperAdmin_login;
	
	@FindBy(xpath="//button[contains(text(),'HR')]")
	private WebElement hR_Login;
	
	@FindBy(xpath="//button[contains(text(),'Staff')]")
	private WebElement staff_login;
	
	@FindBy(xpath="//button[contains(text(),'Test User')]")
	private WebElement testuser_Login;
	
	
	
	
	
	@FindBy(xpath="//h2[@id='swal2-title']")
	private WebElement confirmationMsg;
	
	public LoginPage(WebDriver driver)
	{	
		PageFactory.initElements(driver, this);
	}

	
	public WebElement getMrSuperAdmin_login() {
		return mrSuperAdmin_login;
	}


	public WebElement gethR_Login() {
		return hR_Login;
	}


	public WebElement getStaff_login() {
		return staff_login;
	}


	public WebElement getTestuser_Login() {
		return testuser_Login;
	}


	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getSubmitButton() {
		return SubmitButton;
	}

	public WebElement getConfirmationMsg() {
		return confirmationMsg;
	}

	
	
	
	
	
	
	/*
	 driver.findElement(By.xpath("//input[@id='username']")).sendKeys("admin@onesttech.com");
		driver.findElement(By.xpath("//input[@id='passwordLoginInput']")).sendKeys("12345678");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		System.out.println("Login confirmation message:::::"+driver.findElement(By.xpath("//h2[@id='swal2-title']")).getText());

	 */
}
