package com.redbus.pages;

import org.openqa.selenium.WebElement;

import com.redbus.hooks.TestNGHooks;
import com.redbus.selenium.api.base.WaitConditions;
import com.redbus.selenium.api.constants.Locators;

public class UPIPaymentPage extends TestNGHooks{
	
private WaitConditions wait;
	
	public UPIPaymentPage() {
		wait = new WaitConditions(getDriver());
	}
	
	public PaymentDetailPage clickBackToAllPayment() throws InterruptedException {
		Thread.sleep(3000);
		WebElement backButton = locateElement(Locators.XPATH, "//button[@aria-label='Back to all payment']");
		wait.waitUntilElementClickable(backButton);
		click(backButton);
		return new PaymentDetailPage();
	}

}
