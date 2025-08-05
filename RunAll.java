package Test;

import org.testng.annotations.Test;

import Base.BaseTest;
import Page.FlightSearch;

import Page.LogoutPage;

import Page.loginPage;
import Page.registerPage;

public class RunAll extends BaseTest {
	
	
	@Test(priority=1)
	public void Test3() throws InterruptedException {
		registerPage reg=new registerPage(driver);
		reg.registerClick();
		reg.registerform();
		reg.confirmRegistration();
		
	}
	@Test(priority=2)
	public void Test4() throws InterruptedException {
		loginPage log=new loginPage(driver);
		log.login();
		log.loginForm();
		log.confirmLogin();
	}
	@Test(priority=3)
	public void Test5() throws InterruptedException {
		
		FlightSearch search=new FlightSearch(driver);
		search.flightclick();
		search.flightSearch();
		
		search.BookFlight();
	}
	@Test(priority=4)
	public void Test6() throws InterruptedException {
		LogoutPage logout1=new LogoutPage(driver);
	    logout1.logout();
	}
	

}