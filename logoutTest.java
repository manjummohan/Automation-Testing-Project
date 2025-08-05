package Test;

import org.testng.annotations.Test;

import Base.BaseTest;
import Page.LogoutPage;

public class logoutTest extends BaseTest {
	
   @Test(priority=5)
	
	public void Test5() throws InterruptedException{
	
	LogoutPage logout1=new LogoutPage(driver);
    logout1.logout();

}


}