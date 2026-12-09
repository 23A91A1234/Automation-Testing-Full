package Day1.Task1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class New {
    @Test
    public void mani() throws InterruptedException{
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com/?zx=1793956355639");
        driver.findElement(By.name("q")).sendKeys("maya", Keys.ENTER);

        Thread.sleep(5000);
        driver.quit();

    }
    @Test
    public void arun() throws InterruptedException {
        WebDriverManager.edgedriver().setup();
        WebDriver eswar=new EdgeDriver();
        eswar.manage().window().maximize();
        eswar.get("https://maya.adityauniversity.in/");
        Thread.sleep(5000);
        eswar.quit();

    }

}