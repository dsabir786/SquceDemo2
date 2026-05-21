package com.SauceDemoP2.Test;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Base.BaseClase;
import Pages.HomeSDPage;
import Pages.LoginSDPage;

public class HomePageTest extends BaseClase {
	
	private HomeSDPage homepe;
	@BeforeMethod
	public void setup() {
		homepe= new  HomeSDPage(getDriver());
	}
	
	@Test
	public void homep() {
		homepe.HomeSD1();
	}

}
