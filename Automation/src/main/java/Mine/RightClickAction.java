package Mine;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClickAction {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("http://swisnl.github.io/jQuery-contextMenu/demo.html");
        driver.manage().window().maximize();
        WebElement rightbtn=driver.findElement(By.xpath("/html/body/main/p/span"));
        Actions action=new Actions(driver);
        action.contextClick(rightbtn).build().perform();
        driver.findElement(By.xpath("/html/body/ul/li[3]")).click();
        driver.switchTo().alert().accept();
    }
}
