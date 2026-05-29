package com.omrbranch.utility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BassClass extends ExcelUtils{
	public static WebDriver driver;
	Select select;
	JavascriptExecutor executor;
	Actions actions;

	public void scrolldowntoElement(WebElement element) {
		executor.executeScript("arguments[0].scrollIntoView(true)",element);

	}
	public static   void browserLaunch() {
		driver = new ChromeDriver();
	}
	

	public static void enterApplicationUrl(String url) {
		driver.get(url);
	}

	public static void maximizeWindow() {
		driver.manage().window().maximize();
	}

	public void sendKeysElement(WebElement element, String data) {
		element.sendKeys(data);
	}
	public void sendkeysElementwithEnter(WebElement element, String data) {
		element.sendKeys(data,Keys.ENTER);
	}
	public void clickElement(WebElement element) {
		element.click();
	}

	public String getApplicationTitle() {

		String title = driver.getTitle();
		return title;
	}

	public WebElement findLocatorById(String attributeValue) {
		WebElement element = driver.findElement(By.id(attributeValue));
		return element;
	}

	public WebElement findLocatorByName(String attributeValue) {
		WebElement element = driver.findElement(By.name(attributeValue));
		return element;

	}

	public WebElement findLocatorByClassName(String attributeValue) {
		WebElement element = driver.findElement(By.className(attributeValue));
		return element;

	}

	public WebElement findLocatorByXpath(String exp) {
		WebElement element = driver.findElement(By.xpath(exp));
		return element;
	}

	public String getApplicationUrl() {
		String currentUrl = driver.getCurrentUrl();
		return currentUrl;
	}

	public String getTextElement(WebElement element) {
		String text = element.getText();
		return text;
	}

	public String getDomPropertyElement(WebElement element) {
		String domProperty = element.getDomProperty("value");
		return domProperty;
	}

	public String getDomPropertyElement(WebElement element, String attributeName) {
		String domProperty = element.getDomProperty(attributeName);
		return domProperty;
	}

	public boolean isDisplayedElement(WebElement element) {
		boolean displayed = element.isDisplayed();
		return displayed;
	}

	public boolean isEnabledElement(WebElement element) {
		boolean enabled = element.isEnabled();
		return enabled;
	}

	public boolean isSelectedElement(WebElement element) {
		boolean selected = element.isSelected();
		return selected;
	}

	public void clearTextBox(WebElement element) {
		element.clear();
	}

	public void alertAccept() {
		driver.switchTo().alert().accept();
	}
	public void alertDismiss() {
		driver.switchTo().alert().dismiss();
	}

	public static void closeBrowser() {
		driver.quit();
	}

	public void closeWindow() {
		driver.close();

	}
	public void switchToFrameByIndex(int i) {
		driver.switchTo().frame(i);

	}
	public void switchToFramebyID(String attributevalue) {
		driver.switchTo().frame(attributevalue);
	}
	public void switchToFrameByElement(WebElement element) {
		driver.switchTo().frame(element);
	}
	public void dragAndDrop(WebElement source, WebElement target) {
		actions = new Actions(driver);
		actions.dragAndDrop(source, target).perform();
	}

	public void visibilityOfElement(WebElement element) {
		WebDriverWait driverWait = new WebDriverWait(driver, Duration.ofSeconds(30));
		driverWait.until(ExpectedConditions.visibilityOf(element));
	}

	public void visibilityOfXpath(String locator, int sec) {
		WebDriverWait driverwait = new WebDriverWait(driver, Duration.ofSeconds(sec));
		driverwait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator)));

	}
	public void implicitWait(int secs) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(secs));
	}

	public static void implicitWait() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	public void switchToChildWindow() {
		String windowHandle = driver.getWindowHandle();
		Set<String> windowHandles = driver.getWindowHandles();
		for (String eachWindowId : windowHandles) {
			if (!windowHandle.equals(eachWindowId)) {
				driver.switchTo().window(eachWindowId);
				break;
			}
		}
	}

	public void screenshot(File destFile, WebElement element) throws IOException {
		File source = element.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, destFile);
	}

	public void screenshot(File destFile) throws IOException {
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		File source = screenshot.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, destFile);
	}

	public void sendKeysElementJS(WebElement element, String data) {
		executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].setAttribute('value','" + data + "')", element);
	}
	public void clickJS(WebElement element) {
		executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click()",element);
	}
	public List<String> getAllOptionsText(WebElement element) {
		List<String> allOptionsText = new ArrayList<>();
		select = new Select(element);
		List<WebElement> options = select.getOptions();
		for (WebElement webElement : options) {
			String text = webElement.getText();
			allOptionsText.add(text);
		}
		return allOptionsText;
	}

	public void selectOptionByIndex(WebElement element, int index) {
		visibilityOfElement(element);
		select = new Select(element);
		select.selectByIndex(index);
	}

	public void selectOptionByText(WebElement element, String text) {
		visibilityOfElement(element);
		select = new Select(element);
		select.selectByVisibleText(text);
	}

	public void selectOptionByValue(WebElement element, String attributeValue) {
		visibilityOfElement(element);
		select = new Select(element);
		select.selectByValue(attributeValue);
	}

	public static void main(String[] args) throws IOException {

	}

}
