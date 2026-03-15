package com.redbus.selenium.api.base;

import static com.redbus.general.utils.LoggerUtility.*;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.redbus.selenium.api.constants.Browsers;
import com.redbus.selenium.api.constants.Locators;
import com.redbus.selenium.api.design.Browser;
import com.redbus.selenium.api.design.Element;


public class SeleniumBase extends DriverManager implements Browser, Element {	
	
	private WaitConditions wait;
	
	public SeleniumBase() {
		wait = new WaitConditions(getDriver());
	}

	@Override
	public void click(WebElement ele) {		
		ele.click();	
		pass("Successfully clicked on the given "+ele+" webelement in the DOM.");
	}

	@Override
	public void click(WebElement ele, String jsExpression) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) getDriver();
		jsExecutor.executeScript(jsExpression, ele);
		pass("Successfully clicked on the given "+ele+" webelement in the DOM.");
	}

	@Override
	public void type(WebElement ele, String data) {
		ele.sendKeys(data);
		pass("Successfully typed "+data+" in the given "+ele+" webelement in the DOM.");
	}

	@Override
	public void typeAndEnter(WebElement ele, String data) {
		ele.sendKeys(data, Keys.ENTER);		
		pass("Successfully typed "+data+" and entered in the given "+ele+" webelement in the DOM.");
	}
	
	@Override
	public void clearAndType(WebElement ele, String data) {
		ele.clear();
		ele.sendKeys(data);		
	}


	@Override
	public void dropdownSelectByValue(WebElement ele, String value) {		
		new Select(ele).selectByValue(value);
		pass("Successfully selected "+value+" in the given "+ele+" dropdown webelement in the DOM.");
	}
	
	@Override
	public void dropdownSelectByVisibleText(WebElement ele, String value) {		
		new Select(ele).selectByVisibleText(value);
		pass("Successfully selected "+value+" in the given "+ele+" dropdown webelement in the DOM.");
	}

	@Override
	public String getElementText(WebElement ele) {		
		return ele.getText();
	}

	@Override
	public String getAttributeValue(WebElement ele, String attribute) {		
		return ele.getAttribute(attribute);
	}
		
	@Override
	public void browserLaunch() {	
		setDriver(Browsers.CHROME);
		pass("Successfully Launched Chrome Browser.");
	}

	@Override
	public void browserLaunch(Browsers browserName) {		
		setDriver(browserName);	
		pass("Successfully Launched "+browserName.toString()+" Browser.");
	}

	@Override
	public void loadUrl(String url) {
		getDriver().manage().window().maximize();
		getDriver().get(url);
		pass("Successfully loaded the AUT "+url+" url in the launed Browser.");
	}

	@Override
	public WebElement locateElement(Locators locatorType, String value) {
		switch (locatorType) {
		case ID:
			return getDriver().findElement(By.id(value));
		case NAME:
			return getDriver().findElement(By.name(value));
		case CLASS_NAME:
			return getDriver().findElement(By.className(value));
		case TAG_NAME:
			return getDriver().findElement(By.className(value));
		case LINK_TEXT:
			return getDriver().findElement(By.linkText(value));
		case PARTIAL_LINK_TEXT:
			return getDriver().findElement(By.partialLinkText(value));
		case CSS_SELECTOR:
			return getDriver().findElement(By.cssSelector(value));
		case XPATH:
			return getDriver().findElement(By.xpath(value));
		default:
			throw new IllegalArgumentException("Given locator type was not support.");
		}
	}

	@Override
	public List<WebElement> locateElements(Locators locatorType, String value) {
		switch (locatorType) {
		case ID:
			return getDriver().findElements(By.id(value));
		case NAME:
			return getDriver().findElements(By.name(value));
		case CLASS_NAME:
			return getDriver().findElements(By.className(value));
		case TAG_NAME:
			return getDriver().findElements(By.className(value));
		case LINK_TEXT:
			return getDriver().findElements(By.linkText(value));
		case PARTIAL_LINK_TEXT:
			return getDriver().findElements(By.partialLinkText(value));
		case CSS_SELECTOR:
			return getDriver().findElements(By.cssSelector(value));
		case XPATH:
			return getDriver().findElements(By.xpath(value));
		default:
			throw new IllegalArgumentException("Given locator type was not support.");
		}
	}
	
	
	public WebElement getDynamicXpath(WebElement ele, String relativeXpath) {
	    WebElement dynamicElement = ele.findElement(By.xpath(relativeXpath));
	    return dynamicElement;

	}

	
	public void acceptAlert() {
		getDriver().switchTo().alert().accept();
	}
	
	public void dismissAlert() {
		getDriver().switchTo().alert().dismiss();
	}
	
	public void alertText() {
		getDriver().switchTo().alert().getText();
	}

	
	@Override
	public void close() {
		getDriver().close();		
	}

	@Override
	public void quit() {
		getDriver().quit();		
	}

	@Override
	public void switchToFrame(WebElement ele) {
		wait.waitUntilFrameVisibleAndThenSwitchIt(ele);		
	}

	@Override
	public void switchToMainDocument() {
		getDriver().switchTo().defaultContent();		
	}

	@Override
	public void hover(WebElement ele) {
		Actions action = new Actions(getDriver());
		action.moveToElement(ele).perform();
		
	}
	
	@Override
	public void hoverAndClick(WebElement ele) {
		Actions action = new Actions(getDriver());
		action.moveToElement(ele).click().perform();
		
	}

	
	

}