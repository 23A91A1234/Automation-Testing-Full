package Day13Hovers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

public class KeyActions {

    static WebDriver driver;

    public static void main(String[] args) throws InterruptedException {

        driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/login");
        driver.manage().window().maximize();

        Thread.sleep(2000);

        WebElement username = driver.findElement(By.id("username"));

        // Enter text
        username.sendKeys("tomsmith");

        Thread.sleep(1000);

        // Press TAB
        username.sendKeys(Keys.TAB);

        Thread.sleep(1000);

        WebElement password=driver.findElement(By.xpath("//input[@id='password']"));
        password.sendKeys("SuperSecretPassword!");
        Thread.sleep(1000);

        password.sendKeys(Keys.ENTER);
        Thread.sleep(3000);
        driver.quit();
    }
}
