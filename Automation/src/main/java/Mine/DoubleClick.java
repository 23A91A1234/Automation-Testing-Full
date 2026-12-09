package Mine;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.SourceType;

public class DoubleClick {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
        driver.manage().window().maximize();
        driver.switchTo().frame(driver.findElement(By.xpath(" //iframe[@id='iframeResult']")));
        WebElement box1 = driver.findElement(By.xpath("//input[@id='field1']"));

        WebElement box2 = driver.findElement(By.xpath("//input[@id='field2']"));

        WebElement btn = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));

        box1.clear();
        box1.sendKeys("bhavana");
        Actions action = new Actions(driver);
        action.doubleClick(btn).perform();
        String text=box2.getAttribute("value");
        if(text.equals("bhavana"))
        {
            System.out.println("text Copied..");
        }
        else System.out.println("text not copied");
    }
}
