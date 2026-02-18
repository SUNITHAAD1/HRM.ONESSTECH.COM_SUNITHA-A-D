
package ONESTTECH_WEBDRIVERUTILITY;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	

	public void waitForpageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	public void explicitWait_visiblityOfAllElements(WebDriver driver)
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOfAllElements());
	}

	public void selectByIndex(WebElement driver, int index)
	{
	Select sel = new Select(driver);
	sel.selectByIndex(index);
	}
	
	public void selectByValue(WebElement driver, String value)
	{
	Select sel = new Select(driver);
	sel.selectByValue(value);
	}
	
	public void selectByVisibleText(WebElement driver, String text)
	{
	Select sel = new Select(driver);
	sel.selectByVisibleText(text);
	}
	
	public void selectBycontainsvisibleText(WebElement driver, String cont_visibleText)
	{
	Select sel = new Select(driver);
	sel.deSelectByContainsVisibleText(cont_visibleText);
	}
	
	public void deselectByIndex(WebElement driver, int index)
	{
	Select sel = new Select(driver);
	sel.deselectByIndex(index);
	}
	
	public void deselectByValue(WebElement driver, String value)
	{
	Select sel = new Select(driver);
	sel.deselectByValue(value);
	}
	
	public void deselectByVisibleText(WebElement driver, String text)
	{
	Select sel = new Select(driver);
	sel.deselectByVisibleText(text);
	}
	
	public void deselectBycontainsvisibleText(WebElement driver, String cont_visibleText)
	{
	Select sel = new Select(driver);
	sel.deSelectByContainsVisibleText(cont_visibleText);
	}
	
	public void deselectAll(WebElement driver)
	{
	Select sel = new Select(driver);
	sel.deselectAll();
	}
	
	public void doubleClick(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.doubleClick(element).perform();
	}

	public void scrollToElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.scrollToElement(element).perform();
	}

	public void scrollByAmount(WebDriver driver, int x, int y) {
		Actions act = new Actions(driver);
		act.scrollByAmount(x, y).perform();
	}

	public void moveToElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}

	public void rightClick(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.contextClick(element).perform();
	}

	public void dragAndDrop(WebDriver driver, WebElement ele1, WebElement ele2) {
		Actions act = new Actions(driver);
		act.dragAndDrop(ele1, ele2).perform();
	}

	public void click_action(WebDriver driver, WebElement ele1) {
		Actions act = new Actions(driver);
		act.click(ele1).perform();
	}

	
	public void switchToFrame(WebDriver driver,int index) {
		driver.switchTo().frame(index);
	}

	public void switchToFrame(WebDriver driver,String value) {
		driver.switchTo().frame(value);
	}

	public void switchToFrame(WebDriver driver, WebElement element) {
		driver.switchTo().frame(element);
	}

	public void parentFrame(WebDriver driver) {
		driver.switchTo().parentFrame();
	}

	public void defaultFrame_mainFrame(WebDriver driver) {
		driver.switchTo().defaultContent();
	}

	public void switchToAlert(WebDriver driver) {
		driver.switchTo().alert();
	}

	public void switchToAlert_accept_Confirmation_PopUp(WebDriver driver) {
		driver.switchTo().alert().accept();
	}

	public void switchToAlert_dismiss_Cancel_Popup(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}

	public void switchToAlert_sendkeys_Prompt_PopUp(WebDriver driver,String value) {
		driver.switchTo().alert().sendKeys(value);
	}

	public void switchToAlert_getText(WebDriver driver) {
		driver.switchTo().alert().getText();
	}

	public void switchToWindow_Title(WebDriver driver,String window_Name) {
		Set<String> allwin = driver.getWindowHandles();
		Iterator<String> it = allwin.iterator();
		while (it.hasNext()) {
			driver.switchTo().window(window_Name);
			String title = driver.getTitle();
			if (title.equals("vTiger")) {
				driver.switchTo().window(title);
			}

		}
	}

	public void switchToWindow_currentURL(WebDriver driver,String current_window_URL) {
		Set<String> allwin = driver.getWindowHandles();
		Iterator<String> it = allwin.iterator();
		while (it.hasNext()) {
			driver.switchTo().window(current_window_URL);
			String url = driver.getCurrentUrl();
			if (url.equals("==write url===")) {
				driver.switchTo().window(url);
			}

		}
	}
	
	public void listOfWebElement_if_val_equals(List<WebElement> allEle,String key) throws InterruptedException
	{
		Thread.sleep(1000);
		for (WebElement ele: allEle)
		{
			String val = ele.getText();
			if(val.equals(key))
			{			
				break;		
			}			
			ele.click();
		}
		
	}

}
