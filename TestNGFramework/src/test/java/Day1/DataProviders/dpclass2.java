package Day1.DataProviders;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class  dpclass2{

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();          // Selenium 4 downloads the driver automatically
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/login");
    }

    @Test(dataProvider = "excelLoginData", dataProviderClass = dpclass1.class)
    public void testLogin(String username, String password, String expected) {

        System.out.println("Testing: [" + username + "] / [" + password + "] expected=" + expected);

        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        // The site shows a flash message after every login attempt
        String message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("flash"))).getText();
        System.out.println("Message: " + message);

        if (expected.equalsIgnoreCase("pass")) {
            Assert.assertTrue(message.contains("You logged into a secure area!"),
                    "Valid login failed for: " + username);
            Assert.assertTrue(driver.getCurrentUrl().contains("/secure"),
                    "Not redirected to secure page");
        } else {
            Assert.assertTrue(message.contains("is invalid"),
                    "Invalid login was accepted for: " + username);
            Assert.assertTrue(driver.getCurrentUrl().contains("/login"),
                    "Should stay on login page");
        }
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}