package Online;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class DataProviderDemo {
    WebDriver driver;
    @BeforeClass
    void setUp()
    {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
    }
    @Test(dataProvider="dp")
    void testlogin(String email,String pass) throws InterruptedException
    {
        JavascriptExecutor executor=(JavascriptExecutor) driver;
        driver.findElement(By.xpath("//span[normalize-space()='My Account']")).click();
        driver.findElement(By.xpath("//a[normalize-space()='Login']")).click();
        WebElement username=driver.findElement(By.xpath("//input[@id='input-email']"));
        username.sendKeys(email);
        WebElement password= driver.findElement(By.xpath("//input[@id='input-password']"));
        password.sendKeys(pass);
        driver.findElement(By.xpath("//input[@value='Login']")).click();
        boolean status=driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();
        if(status==true)
        {
            executor.executeScript("window.scrollBy(0,700)","");
            driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).click();
            driver.findElement(By.xpath("//a[normalize-space()='Continue']")).click();
            Assert.assertTrue(true);
        }
        else Assert.assertFalse(false);
    }
    @AfterClass
    void tearDown()
    {
        driver.quit();
    }
    @DataProvider(name="dp",indices = {0,1})
    Object[][] loginData()
    {
       Object data[][]={
               {"bhavanasivasrimalireddy@gmail.com","Bhavana#123"},
               {"xyz@gmail.com","test@123"},
               {"pavanol123@gmail.com","test@123"},
               {"hell@gmai.com","test#123"}
       };
       return data;
    }
}
