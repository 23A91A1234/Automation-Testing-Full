package Day13Hovers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActions {

    static WebDriver driver;

    public static void main(String[] args) throws InterruptedException {

        driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/hovers");
        driver.manage().window().maximize();

        Thread.sleep(2000);

        // Locate first image
        WebElement image = driver.findElement(
                By.xpath("(//div[@class='figure'])[1]"));

        // Create Actions class object
        Actions act = new Actions(driver);

        // Mouse hover action
        act.moveToElement(image).perform();

        Thread.sleep(2000);

        // Get displayed name
        WebElement name = driver.findElement(
                By.xpath("(//h5)[1]"));

        System.out.println("User Name: " + name.getText());

        // Click View Profile
        driver.findElement(
                By.xpath("(//a[text()='View profile'])[1]")).click();

        Thread.sleep(2000);

        driver.quit();
    }
}
