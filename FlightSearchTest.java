package Test;

import org.testng.annotations.Test;

import Base.BaseTest;
import Page.FlightSearch;

public class FlightSearchTest extends BaseTest{
	
	@Test(priority=4)
	
	public void flight1() throws InterruptedException {
		
		FlightSearch search=new FlightSearch(driver);
		search.flightclick();
		search.flightSearch();
	}

}