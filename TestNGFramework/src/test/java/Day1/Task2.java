package Day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Task2{
    @Test
    public void mani() throws InterruptedException{
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com/");
        String actualTitle=driver.getTitle();
        String expectedTitle="Google";
        Assert.assertEquals(expectedTitle, actualTitle,"Title is mismatched");

        Thread.sleep(5000);
        driver.quit();
    }
}