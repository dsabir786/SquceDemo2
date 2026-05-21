package com.SauceDemoP2.Test;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import ActionDriver.ActionDriver;
import Base.BaseClase;
import Pages.HomeSDPage;
import Pages.LoginSDPage;

public class Login_HomeTest extends BaseClase{

	private LoginSDPage loghinp;
	private HomeSDPage homepe;

	@BeforeMethod
	public void setup() {
		loghinp = new LoginSDPage(getDriver());
		homepe= new  HomeSDPage(getDriver());

	}
	
	@Test
	public void lopiner() {
		loghinp.SdLogin("standard_user", "secret_sauce");
		homepe.HomeSD1();

	}
	
}
