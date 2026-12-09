package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomeNavigations {

    WebDriver driver;
    JavascriptExecutor executor;
    WebDriverWait mywait;
    public HomeNavigations(WebDriver driver,
                           JavascriptExecutor executor) {

        this.driver = driver;
        this.executor = executor;
        this.mywait=new WebDriverWait(this.driver,Duration.ofSeconds(10));
    }
    By Owlcode =  By.xpath("//a[text()='Owl Code']");
    public void navigate() throws InterruptedException {
//          Thread.sleep(2000);
           mywait.until(ExpectedConditions.visibilityOfElementLocated(Owlcode));
            driver.findElement(Owlcode).click();
    }
}