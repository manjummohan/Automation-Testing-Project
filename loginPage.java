package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;

public class loginPage {

    //private WebDriver driver;
    private WebDriverWait wait;

    public loginPage(WebDriver driver) {
        //this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));  // Adjust wait time as needed
    }

    public void login() {
        WebElement login1 = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("sign-in")));
        login1.click();
    }

    public void loginForm() throws InterruptedException {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("userName"))).sendKeys("manjummohan123");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys("Manju@12345");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.elementToBeClickable(By.name("submit"))).click();
    }

    public void confirmLogin() {
        WebElement loginSuccessful = wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[1]/td/h3")));
        Assert.assertTrue(loginSuccessful.isDisplayed());
        System.out.println("Login Successfully");
    }
}
