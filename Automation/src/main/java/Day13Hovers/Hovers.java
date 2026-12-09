package Day13Hovers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class Hovers {
    public static void main(String args[])
    {
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/hovers");
        driver.manage().window().maximize();
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(By.xpath("(//img[@src='/img/avatar-blank.jpg'])[1]"))).perform();
        driver.findElement(By.xpath("//*[@id=\"content\"]/div/div[1]/div/a")).click();
//        Thread.sleep(3000);
//        driver.quit();
    }
}
