package org.example;
import Session1.AllDrivers;
import Session1.Dropdown;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() throws  InterruptedException{
//            WebDriverManager.chromedriver().setup();
//            WebDriver driver=new ChromeDriver();
//            driver.get("https://maya.adityauniversity.in/");
//            driver.manage().window().maximize();
//            Thread.sleep(3000);
//            driver.findElement(By.xpath("//a[.='Login']")).click();
//            Thread.sleep(4000);
//            JavascriptExecutor executor=(JavascriptExecutor) driver;
//            executor.executeScript("window.scrollBy(0,200)");
//        driver.findElement((By.name("roll_no"))).sendKeys("23A91A1234");
//        Thread.sleep(4000);
//        driver.findElement(By.name("password")).sendKeys("Bhavana#123");
////        System.out.println(name.getText());
//        AllDrivers.main(new String[]{});
        Dropdown.main(new String[]{});
//            driver.quit();
        }
}
