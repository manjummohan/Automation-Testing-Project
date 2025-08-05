package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;

public class registerPage {

    //private WebDriver driver;
    private WebDriverWait wait;

    public registerPage(WebDriver driver) {
        //this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));  // Wait for up to 30 seconds
    }

    public void registerClick() {
        WebElement register = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[2]/td/table/tbody/tr/td[2]/a")));
        register.click();
    }

    public void registerform() throws InterruptedException {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName"))).sendKeys("Manju");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("lastName"))).sendKeys("Mohan");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("phone"))).sendKeys("987654394");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("userName"))).sendKeys("Manju1234");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("address1"))).sendKeys("Risaya");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("city"))).sendKeys("Adoor");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("state"))).sendKeys("Pathanamthitta");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("postalCode"))).sendKeys("689654");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("country"))).sendKeys("India");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email"))).sendKeys("manjummohan123");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys("Manju@12345");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("confirmPassword"))).sendKeys("Manju@12345");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.elementToBeClickable(By.name("submit"))).click();
    }

    public void confirmRegistration() {
        WebElement registerSuccessful = wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[3]/td/p[2]/font")));
        Assert.assertTrue(registerSuccessful.isDisplayed());
        System.out.println("Thank you for registering");
    }
}