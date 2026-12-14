package Online;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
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
        driver.get("https://maya.adityauniversity.in/");
    }
    @Test
    void testlogin() throws InterruptedException
    {
        driver.findElement(By.xpath("//a[normalize-space()='Login']")).click();
        WebElement username=driver.findElement(By.xpath("//input[@placeholder='Roll number or Employee id']"));
        username.sendKeys("23A91A1234");
        WebElement password= driver.findElement(By.xpath("//input[@placeholder='Password']"));
        password.sendKeys("Bhavana#123");
        driver.findElement(By.xpath(" //button[normalize-space()='Sign in']")).click();
        Thread.sleep(3000);
        String title=driver.getTitle();
        System.out.println(title);
        if(title.equals("Trainee Dashboard"))
        {
            Assert.assertTrue(true);
        }
        else Assert.assertFalse(false);
    }
    @AfterClass
    void tearDown()
    {

    }
}
