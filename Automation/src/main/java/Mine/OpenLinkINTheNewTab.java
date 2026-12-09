package Mine;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenLinkINTheNewTab {
    public static void main(String[] args) {
         WebDriver driver = new ChromeDriver();

        driver.get("https://maya.adityauniversity.in/");
        driver.manage().window().maximize();
        WebElement link=driver.findElement(By.xpath("//a[@href='/hackathon']"));
        Actions actions=new Actions(driver);
        actions.keyDown(Keys.CONTROL).click(link).keyDown(Keys.CONTROL).perform();

    }
}
