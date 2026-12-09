package Session1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {
    public static void main(String args[]) throws InterruptedException
    {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//a[.='Dropdown']")).click();
        Thread.sleep(3000);
        Select course= new Select(driver.findElement(By.xpath("//select[@id='dropdown']")));
//        course.selectByVisibleText("Option 1");
//        course.selectByValue("2");
        course.selectByIndex(1);
        Thread.sleep(3000);
        driver.quit();
    }
}
