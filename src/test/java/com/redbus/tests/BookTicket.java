package com.redbus.tests;

import org.testng.annotations.Test;

import com.redbus.hooks.TestNGHooks;
import com.redbus.pages.HomePage;

public class BookTicket extends TestNGHooks{

	
	@Test
	public void book() throws InterruptedException{
		new HomePage()
			.selectFromcCity("Coimbatore")
			.selectPickupDropPoint("Hopes College, Coimbatore")
			.selectToLocation("bangalore")
			.selectPickupDropPoint("Anand Rao Circle, Bangalore")
			.selectdate("May 2026", "7")
			.clickSearchBuses()
			.getBusName("7Hills roadways")
			.getAvailableSeatInLower()
			.selectSeat("L9")
			.clickBoardingAndDroppingPoint()
			.selectBoardingPoint("Gandhipuram")
			.selectPickupPoint("Electronic City")
			.clickPassangerInfo()
			.enterPhoneNumber("9876543210")
			.enterEmailID("samepletest@gmail.com")
			.selectSate("Tamil Nadu")
			.enterPassangerName("Ram")
			.enterPassangerAge("32")
			.selectGender()
			.insuraceSelection("insuranceRejectText")
			.clickContinueBooking()
			.payUPI()
			.clickBackToAllPayment()
			.payCreditOrDebit()
			.enterCardNumber("5454545454545454")
			.enterCardholderName("Ram")
			.enterDate("12/27")
			.enterCVV("123");
//			.clickBackToAllPayment();
	}
}
