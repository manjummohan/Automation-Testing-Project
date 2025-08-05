package Test;

import org.testng.annotations.Test;

import Base.BaseTest;
import Page.registerPage;

public class registerTest extends BaseTest {
	
@Test(priority=2)
	
	public void Test2() throws InterruptedException {
	   

		registerPage reg=new registerPage(driver);
		reg.registerClick();
		reg.registerform();
	}


}