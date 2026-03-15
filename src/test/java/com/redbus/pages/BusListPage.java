package com.redbus.pages;

import java.awt.Window;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.browsingcontext.Locator;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.redbus.hooks.TestNGHooks;
import com.redbus.selenium.api.base.WaitConditions;
import com.redbus.selenium.api.constants.Locators;

public class BusListPage extends TestNGHooks{
	
	private WaitConditions wait;
	
	public BusListPage() {
		wait= new WaitConditions(getDriver());
	}
	
	public List<WebElement> redDealInfo;
	
	
	String timeFareBoWrap ="//ul[@class='srpList__ind-search-styles-module-scss-EOdde']/li/div[contains(@class,'timeFareBoWrap')]";
	
	public BusListPage getAllbus() {
		locateElements(Locators.XPATH, "//ul[@class='srpList__ind-search-styles-module-scss-EOdde']");
		return this;
	}
	
	public BusListPage getRedDealinfo() {
		redDealInfo = locateElements(Locators.XPATH, "//ul[@class='srpList__ind-search-styles-module-scss-EOdde']/li/div[contains(@class,'hero')]");
		return this;
	}
	public BusListPage getHeaderDetailSeparatly(String requiredData) { //requiredData = description_text or discount_text
		locateElements(Locators.XPATH, "//ul[@class='srpList__ind-search-styles-module-scss-EOdde']/li/div[contains(@class,'hero')]//span[contains(@class,'"+requiredData+"')]");
		return this;
	}
	
	public BusDetailsPage getBusName(String requBus) throws InterruptedException {
//		List<WebElement> allBusNames = locateElements(Locators.XPATH, timeFareBoWrap+"//div[contains(@class,'travelsName')]");
//		List<WebElement> allBusNames = locateElements(Locators.XPATH, "//div[contains(@class,'travelsName')]");
		
		JavascriptExecutor js = (JavascriptExecutor) getDriver();
		List<WebElement> allBus = wait.waitUntilVisibilityOfAllElementsLocatedBy(Locators.XPATH, "//div[contains(@class,'travelsName')]");
		for(WebElement bus : allBus) {
			System.out.println(getElementText(bus));
			if(getElementText(bus).equalsIgnoreCase(requBus)) {
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", bus);
	            wait.waitUntilElementClickable(bus);
				click(bus);
				break;
			}
		}
		return new BusDetailsPage();
	}
	
}