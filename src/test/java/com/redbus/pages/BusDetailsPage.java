package com.redbus.pages;

import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.redbus.hooks.TestNGHooks;
import com.redbus.selenium.api.base.WaitConditions;
import com.redbus.selenium.api.constants.Locators;

public class BusDetailsPage extends TestNGHooks{
	
	private WaitConditions wait;
	
	public BusDetailsPage() {
		wait = new WaitConditions(getDriver());
	}
	public List<WebElement> seatInfo;
	JavascriptExecutor js = (JavascriptExecutor) getDriver();

	
	public BusDetailsPage getAvailableSeatInLower() throws InterruptedException {
		
		Thread.sleep(5000);
		seatInfo = locateElements(Locators.XPATH, "//h3[text()='Lower deck']/ancestor::div/span/span[contains(@class,'sleeperPrice')]");
		js.executeScript("window.scrollBy(0,800)");
		System.out.println("Total seats found: " + seatInfo.size());
		for(WebElement seat : seatInfo) {
//			System.out.println(seat);
			String price = getElementText(seat);
			WebElement seatName = getDynamicXpath(seat, "./parent::span");
			if(!getElementText(seat).equalsIgnoreCase("Sold")) {
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", seat);
				System.out.println(getAttributeValue(seatName, "id")+" = "+price);
			}
		}
	return this;
	}
	
	public BusDetailsPage selectSeat(String seatNum) {

		for(WebElement seat : seatInfo) {
			WebElement seatName = getDynamicXpath(seat, "./parent::span");
			if(!getElementText(seat).equalsIgnoreCase("Sold")) {
				if(getAttributeValue(seatName, "id").equalsIgnoreCase(seatNum)) {
					WebElement seatselected = locateElement(Locators.ID, seatNum);
					click(seatselected);
				}
			}
		}
	return this;
	}
	public BusDetailsPage clickBoardingAndDroppingPoint() {
		WebElement boardAndPiclup = locateElement(Locators.XPATH, "//button[text()='Select boarding & dropping points']");
		wait.waitUntilElementClickable(boardAndPiclup);
		click(boardAndPiclup);
		return this;
	}
	
	public BusDetailsPage selectBoardingPoint(String boardingPoint) {
		WebElement boarding = locateElement(Locators.XPATH, "//div[text()='"+boardingPoint+"']");
		js.executeScript("window.scrollBy(0,800)");
		wait.waitUntilVisibilityOfElement(boarding);
		click(boarding);
		return this;
	}
	
	public BusDetailsPage selectPickupPoint(String pickupPoint) {
		click(locateElement(Locators.XPATH, "//div[text()='"+pickupPoint+"']"));
		return this;
	}
	
	public BusDetailsPage clickPassangerInfo() {
		WebElement passengerTab = locateElement(Locators.XPATH, "//span[text()='3. Passenger Info']");
		wait.waitUntilElementClickable(passengerTab);
		click(passengerTab);
		return this;
	}
	
	public BusDetailsPage enterPhoneNumber(String phone) throws InterruptedException {
		Thread.sleep(5000);
		WebElement phoneNumberField = locateElement(Locators.XPATH, "//input[@type='numeric']");
		wait.waitUntilVisibilityOfElement(phoneNumberField);
		click(phoneNumberField);
		clearAndType(phoneNumberField, phone);
		return this;
	}
	
	public BusDetailsPage enterEmailID(String email) {
		clearAndType(locateElement(Locators.XPATH, "//input[@placeholder='Enter email id']"), email);
		return this;
	}
	
	public BusDetailsPage selectSate(String State) {
		WebElement stateselection = locateElement(Locators.ID, "0_201");
		wait.waitUntilElementClickable(stateselection);
		click(stateselection);
		WebElement searchState = locateElement(Locators.XPATH, "//input[@placeholder='Search for state']");
		wait.waitUntilVisibilityOfElement(searchState);
		clearAndType(searchState, State);
		click(locateElement(Locators.XPATH, "//div[text()='Tamil Nadu']"));
		return this;
	}
	
	public BusDetailsPage enterPassangerName(String name) {
		clearAndType(locateElement(Locators.XPATH, "//input[@placeholder='Enter your Name']"), name);
		return this;
	}
	
	
	public BusDetailsPage enterPassangerAge(String age) {
		clearAndType(locateElement(Locators.XPATH, "//input[@placeholder='Enter Age']"), age);
		return this;
	}
	
	public BusDetailsPage selectGender() {
		click(locateElement(Locators.XPATH, "//div[@aria-label='Male']"));
		return this;
	}
	
	public BusDetailsPage insuraceSelection(String insurance) {
		click(locateElement(Locators.ID, insurance));
		return this;
	}
	public PaymentDetailPage clickContinueBooking() {
		click(locateElement(Locators.XPATH, "//button[text()='Continue booking']"));
		return new PaymentDetailPage();
	}

}
