package Online;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

public class OrangeHRMTest {
    WebDriver driver;
    @Test(priority = 1)
    void openApp()
    {
        driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
    }
    @Test(priority = 2)
    void testLogo() throws InterruptedException{
        Thread.sleep(2000);
        boolean status=driver.findElement(By.xpath(" //img[@alt='company-branding']")).isDisplayed();
        System.out.println("Logo Diaplayed  : "+status);
    }
    @Test(priority = 3)
    void testLogin(){
        driver.findElement(By.xpath(" //input[@placeholder='Username']")).sendKeys("Admin");
        driver.findElement(By.xpath(" //input[@placeholder='Password']")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
    }
    @Test(priority = 4)
    void testLogout()
    {
        driver.quit();
    }


}
