package com.SauceDemoP2.Test;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import ActionDriver.ActionDriver;
import Base.BaseClase;
import Pages.HomeSDPage;
import Pages.LoginSDPage;

public class LoginTest extends BaseClase{

	private LoginSDPage loghinp;

	@BeforeMethod
	public void setup() {
		loghinp = new LoginSDPage(getDriver());

	}
	
	@Test
	public void lopiner() {
		loghinp.SdLogin("standard_user", "secret_sauce");

	}
	
}
