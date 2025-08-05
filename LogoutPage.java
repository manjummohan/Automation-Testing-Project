package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LogoutPage {
	
	
	private WebDriver driver;
	
	
	public LogoutPage(WebDriver driver) {
		this.driver = driver;
		
		}
	public void logout() throws InterruptedException {
		
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(3000);
		driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[2]/td/table/tbody/tr/td[1]"));
		System.out.println("Successfully Logout, redirected to Home Page");
	}
	

}
