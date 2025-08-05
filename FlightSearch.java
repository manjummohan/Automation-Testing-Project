package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;


public class FlightSearch {
	
	private WebDriver driver;
	
	
	public FlightSearch(WebDriver driver) {
		this.driver = driver;
		
		}
	
	public void flightclick() throws InterruptedException {
		
		Thread.sleep(1000);
		WebElement flight=driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[1]/table/tbody/tr/td/table/tbody/tr/td/table/tbody/tr[2]/td[2]/a"));
		flight.click();
	}
	
	public void flightSearch() throws InterruptedException {
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[2]/td[2]/b/font/input[2]")).click();
	    
		Thread.sleep(1000);
	    WebElement passengers=driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[3]/td[2]/b/select"));
	    Select pass=new Select(passengers);
        pass.selectByVisibleText("2");
        
        Thread.sleep(1000);
        WebElement departure=driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[4]/td[2]/select"));
	    Select depart=new Select(departure);
        depart.selectByVisibleText("Portland");
        
        Thread.sleep(1000);
        WebElement month=driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[7]/td[2]/select[1]"));
	    Select month1=new Select(month);
        month1.selectByVisibleText("June");
        
        Thread.sleep(1000);
        WebElement day=driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[7]/td[2]/select[2]"));
	    Select day1=new Select(day);
        day1.selectByVisibleText("10");
        
        Thread.sleep(1000);
        WebElement arrive=driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[6]/td[2]/select"));
	    Select arrive1=new Select(arrive);
        arrive1.selectByVisibleText("Paris");
        
        Thread.sleep(1000);
        WebElement arriveMonth=driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[7]/td[2]/select[1]"));
	    Select arriveMonth1=new Select(arriveMonth);
	    arriveMonth1.selectByVisibleText("October");
        
	    Thread.sleep(1000);
        WebElement arrivedate=driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[7]/td[2]/select[2]"));
	    Select arrivedate1=new Select(arrivedate);
	    arrivedate1.selectByVisibleText("19");
	    
	    Thread.sleep(1000);
	    driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[9]/td[2]/font/font/input[2]")).click();
	    
	    Thread.sleep(1000);
        WebElement Airline=driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[10]/td[2]/select"));
	    Select airline1=new Select(Airline);
	    airline1.selectByVisibleText("Unified Airlines");
	    
	    Thread.sleep(1000);
	    driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[5]/td/form/table/tbody/tr[14]/td/input")).click();
	    Thread.sleep(1000);
	}

	    public void BookFlight() throws InterruptedException {
	    	
	    	Thread.sleep(1000);
			String book=driver.getTitle();
			System.out.println("After flight finder - No Seats Available  :" +book);
	    	
	    }

}