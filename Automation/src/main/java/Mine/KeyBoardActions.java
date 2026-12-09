package Mine;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.time.Duration;

public class KeyBoardActions {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://text-compare.com/");
        WebElement input1=driver.findElement(By.xpath("//textarea[@id='inputText1']"));
        input1.sendKeys("bhavana isa a good girl");
        Actions actions=new Actions(driver);
        //CTRL+A--select the text
        actions.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();

        //CTRL+C -- copy the text
        actions.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();

        //TAB -- shift to 2nd box
        actions.keyDown(Keys.TAB).keyUp(Keys.TAB);

        //CTRL+V -- paste the text
        actions.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
    }
}
