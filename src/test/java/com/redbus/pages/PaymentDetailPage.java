package com.redbus.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.redbus.hooks.TestNGHooks;
import com.redbus.selenium.api.base.WaitConditions;
import com.redbus.selenium.api.constants.Locators;

public class PaymentDetailPage extends TestNGHooks{
	
private WaitConditions wait;
	
	public PaymentDetailPage() {
		wait = new WaitConditions(getDriver());
	}
	JavascriptExecutor js = (JavascriptExecutor) getDriver();
	
	public UPIPaymentPage payUPI() throws InterruptedException {
		Thread.sleep(10000);
		WebElement upi = locateElement(Locators.XPATH, "//div[@aria-label='Pay through QR code']");
		wait.waitUntilElementClickable(upi);
		click(upi);
		return new UPIPaymentPage();
	}
	
	public CardDetailsPage payCreditOrDebit() {
		WebElement card = locateElement(Locators.XPATH, "//div[text()='Add credit/debit card']");
		wait.waitUntilElementClickable(card);
		click(card);
		return new CardDetailsPage();
	}

}
