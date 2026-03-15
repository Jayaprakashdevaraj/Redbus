package com.redbus.selenium.api.base;

import java.util.List;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.browsingcontext.Locator;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.redbus.selenium.api.constants.Locators;

import io.cucumber.core.internal.com.fasterxml.jackson.annotation.JacksonInject.Value;

public class WaitConditions extends SynchronizationWait {
	
	public WaitConditions(WebDriver driver) {
		setWait(driver);
	}

	public WebElement waitUntilVisibilityOfElement(WebElement element) {
		return getWait().until(ExpectedConditions.visibilityOf(element));
	}
	
	public List<WebElement> waitUntilVisibilityOfAllElements(List<WebElement> elements) {
	    return getWait().until(ExpectedConditions.visibilityOfAllElements(elements));
	}
			
	public List<WebElement> waitUntilVisibilityOfAllElementsLocatedBy(Locators locatorType, String value) {
		By locator;

	    switch (locatorType) {
	    case ID:
	        locator = By.id(value);
	        break;
	    case NAME:
	        locator = By.name(value);
	        break;
	    case CLASS_NAME:
	        locator = By.className(value);
	        break;
	    case TAG_NAME:
	        locator = By.tagName(value);
	        break;
	    case LINK_TEXT:
	        locator = By.linkText(value);
	        break;
	    case PARTIAL_LINK_TEXT:
	        locator = By.partialLinkText(value);
	        break;
	    case CSS_SELECTOR:
	        locator = By.cssSelector(value);
	        break;
	    case XPATH:
	        locator = By.xpath(value);
	        break;
	    default:
	        throw new IllegalArgumentException("Given locator type was not supported.");
	    }

	    return getWait().until(
	            ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}	
	
	public Boolean waitUnitlInVisibilityOfElement(WebElement element) {
		return getWait().until(ExpectedConditions.invisibilityOf(element));
	}
	

	public WebElement waitUntilElementClickable(WebElement element) {
		return getWait().until(ExpectedConditions.elementToBeClickable(element));
	}
	
	public WebDriver waitUntilFrameVisibleAndThenSwitchIt(WebElement element) {
		return getWait().until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(element));
	}

}