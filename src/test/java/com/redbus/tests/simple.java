package com.redbus.tests;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.redbus.hooks.TestNGHooks;
import com.redbus.selenium.api.base.WaitConditions;
import com.redbus.selenium.api.constants.Locators;

public class simple extends TestNGHooks{
	private WaitConditions wait;
	
	public simple() {
		wait= new WaitConditions(getDriver());
	}
	
	@Test
	public void run() throws InterruptedException {
		clearAndType(locateElement(Locators.ID, "srcinput"), "Coimbatore");
		Thread.sleep(5000);
		WebElement pickuplocation = locateElement(Locators.XPATH, "//div[@aria-label='Search suggestions list']//div[@role='heading'][text()='Gandhipuram, Coimbatore']");
		wait.waitUntilVisibilityOfElement(pickuplocation);
		click(pickuplocation);
		
		clearAndType(locateElement(Locators.ID, "destinput"), "Bangalore");
		Thread.sleep(5000);
		WebElement pickuplocation2 = locateElement(Locators.XPATH, "//div[@aria-label='Search suggestions list']//div[@role='heading'][text()='Anand Rao Circle, Bangalore']");
		wait.waitUntilVisibilityOfElement(pickuplocation2);
		click(pickuplocation2);
		
		click(locateElement(Locators.XPATH, "//div[@role='combobox']"));
		Thread.sleep(5000);
		String currentMonth = getElementText(locateElement(Locators.XPATH, "//p[@aria-live='polite']"));
		WebElement clickNext = locateElement(Locators.XPATH, "//i[contains(@aria-label,'Next month,')]");
		System.out.println(currentMonth); 
		List<WebElement> allBusNames = locateElements(Locators.XPATH, "//ul[@class='srpList__ind-search-styles-module-scss-EOdde']/li/div[contains(@class,'timeFareBoWrap')]//ul[@class='srpList__ind-search-styles-module-scss-EOdde']/li/div[contains(@class,'timeFareBoWrap')]//div[contains(@class,'travelsName')]");
		Thread.sleep(10000);
//		wait.waitUntilVisibilityOfAllElements(allBusNames);
		for(WebElement bus : allBusNames) {
			System.out.println(getElementText(bus));
			if(getElementText(bus).equals("City Travels")) {
				click(bus);
			}
		}
	
	

		
	}

}
