package com.redbus.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.browsingcontext.Locator;

import com.redbus.hooks.TestNGHooks;
import com.redbus.selenium.api.base.SeleniumBase;
import com.redbus.selenium.api.base.WaitConditions;
import com.redbus.selenium.api.constants.Locators;

public class HomePage extends TestNGHooks{
	private WaitConditions wait;
	
	public HomePage() {
		wait= new WaitConditions(getDriver());
	}
	
	public HomePage selectFromcCity(String city) {
		clearAndType(locateElement(Locators.ID, "srcinput"), city);
		return this;
	}
	public HomePage selectPickupDropPoint(String pickuplock) throws InterruptedException {
		//wait.waitUnitlVisibilityOfElement(locateElement(Locators.XPATH, "//div[@aria-label='Search suggestions list']//div[@role='heading']"));
		Thread.sleep(5000);
		WebElement pickuplocation = locateElement(Locators.XPATH, "//div[@aria-label='Search suggestions list']//div[@role='heading'][text()='"+pickuplock+"']");
		wait.waitUntilVisibilityOfElement(pickuplocation);
		click(pickuplocation);


/*		List<WebElement> pickupLocations = locateElements(Locators.XPATH, "//div[@aria-label='Search suggestions list']//div[@role='heading']");
		wait.waitUntilVisibilityOfAllElements(pickupLocations); // Gandhipuram, Coimbatore
		for(WebElement pickup : pickupLocations) {
			if(pickup.getText().equalsIgnoreCase(reqPickup)){
				click(pickup);
				break;
			}
		}
*/		return this;
	}
	
	public HomePage selectToLocation(String toLocation) {
		clearAndType(locateElement(Locators.ID, "destinput"), toLocation);
		return this;		
	}
	
	public HomePage selectdate(String reqMonth, String date) throws InterruptedException {
		click(locateElement(Locators.XPATH, "//div[@role='combobox']"));
		Thread.sleep(5000);
		String currentMonth = getElementText(locateElement(Locators.XPATH, "//p[@aria-live='polite']"));
		WebElement clickNext = locateElement(Locators.XPATH, "//i[contains(@aria-label,'Next month,')]");
	
		while(!currentMonth.contains(reqMonth)) {
			click(clickNext);
			currentMonth = getElementText(locateElement(Locators.XPATH, "//p[@aria-live='polite']"));
		}
		click(locateElement(Locators.XPATH, "//span[text()='"+date+"']"));
		return this;
	}
	public BusListPage clickSearchBuses() {
		click(locateElement(Locators.XPATH, "//button[text()='Search buses']"));
		return new BusListPage();
	}

}
