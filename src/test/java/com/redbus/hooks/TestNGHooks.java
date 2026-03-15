package com.redbus.hooks;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.redbus.selenium.api.base.SeleniumBase;

public class TestNGHooks extends SeleniumBase{

	@BeforeMethod
	public void beforeMethod() {
		browserLaunch();		
		loadUrl("https://www.redbus.in/");
	}
	
	@AfterMethod
	public void afterMethod() {
//		quit();
	}

}
