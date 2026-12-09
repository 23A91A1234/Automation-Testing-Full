package Day4;

import Session1.Dropdown;
import Session1.AllDrivers;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class LoginTest {
    public static void main(String[] args) throws  InterruptedException{
            WebDriverManager.chromedriver().setup();
            WebDriver driver=new ChromeDriver();
            driver.get("https://maya.adityauniversity.in/");
            driver.manage().window().maximize();
            Thread.sleep(3000);
            driver.findElement(By.xpath("//a[.='Login']")).click();
            Thread.sleep(4000);
            JavascriptExecutor executor=(JavascriptExecutor) driver;
            executor.executeScript("window.scrollBy(0,200)");
        driver.findElement((By.name("roll_no"))).sendKeys("23A91A1234");
        Thread.sleep(4000);
        driver.findElement(By.name("password")).sendKeys("Bhavana#123");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(3000);
            driver.quit();
    }

}
