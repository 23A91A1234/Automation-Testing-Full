package Mine;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://ui.vision/demo/webtest/frames");
        driver.manage().window().maximize();
        //Frame 1
        WebElement frame1=driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
        driver.switchTo().frame(frame1);//passed frame as a webelement.
        driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("welcome");
        //switching to Frame 2
        driver.switchTo().defaultContent();
        WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
        driver.switchTo().frame(frame2);
        driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("selenium");
        //a frame containing iframe
        //Frame 3
        driver.switchTo().defaultContent();
        WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
        driver.switchTo().frame(frame3);
        driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("Bhavana");
        //interaction with iframe
//        WebElement innerFrame= driver.findElement(By.id("mG61Hd"));
//        driver.switchTo().frame(innerFrame);
        // or
        driver.switchTo().frame(0);
        WebElement ele=driver.findElement(By.xpath("(//div[@class='AB7Lab Id5V1'])[2]"));
        JavascriptExecutor executor=(JavascriptExecutor) driver;
        executor.executeScript("arguments[0].click()",ele);
        driver.switchTo().defaultContent();
    }
}
