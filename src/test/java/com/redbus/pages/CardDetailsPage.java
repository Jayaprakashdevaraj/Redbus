package com.redbus.pages;

import com.redbus.hooks.TestNGHooks;
import com.redbus.selenium.api.base.WaitConditions;
import com.redbus.selenium.api.constants.Locators;

public class CardDetailsPage  extends TestNGHooks{
	
private WaitConditions wait;
	
	public CardDetailsPage() {
		wait = new WaitConditions(getDriver());
	}
	
	public CardDetailsPage enterCardNumber(String CardNumber) {
		clearAndType(locateElement(Locators.ID, "cardNumber-input"), CardNumber);
		return this;
	}
	
	public CardDetailsPage enterCardholderName(String holdername) {
		clearAndType(locateElement(Locators.ID, "cardHoldersName-input"), holdername);
		return this;
	}
	
	public CardDetailsPage enterDate(String date) {
		clearAndType(locateElement(Locators.ID, "cvv-input"), date);
		return this;
	}
	
	public CardDetailsPage enterCVV(String CVVNumber) {
		clearAndType(locateElement(Locators.ID, "cvv-input"), CVVNumber);
		return this;
	}
	
	public PaymentDetailPage clickBackToAllPayment() {
		click(locateElement(Locators.XPATH, "//button[@aria-label='Back to all payment']"));
		return new PaymentDetailPage();
	}


}
