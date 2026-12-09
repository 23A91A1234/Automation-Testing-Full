package Mine;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class MouseActions {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo.opencart.com/");
        driver.manage().window().maximize();
        WebElement desktop= driver.findElement(By.xpath("//*[@id=\"narbar-menu\"]/ul/li[1]/a"));
        WebElement mac= driver.findElement(By.xpath("//*[@id=\"narbar-menu\"]/ul/li[1]/div/div/ul/li[2]/a"));
        Actions action=new Actions(driver);
        action.moveToElement(desktop).moveToElement(mac).click().build().perform();



    }
}
