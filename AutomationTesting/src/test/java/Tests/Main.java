package Tests;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class Main {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        JavascriptExecutor executor= (JavascriptExecutor) driver;

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://maya.adityauniversity.in/");
        driver.manage().window().maximize();

        LoginTest lt=new LoginTest(driver,executor);
        lt.test();
        HomeNavigationTest ht=new HomeNavigationTest(driver,executor);
        ht.go();
    }
}
