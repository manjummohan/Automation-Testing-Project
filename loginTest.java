package Test;

import org.testng.annotations.Test;

import Base.BaseTest;
import Page.loginPage;

public class loginTest extends BaseTest {
	
@Test(priority=3)
	
	public void Test3() throws InterruptedException {
		
	    loginPage log=new loginPage(driver);
		log.login();
		log.loginForm();
		log.confirmLogin();
		

}
}