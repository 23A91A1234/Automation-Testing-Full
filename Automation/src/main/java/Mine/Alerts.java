package Mine;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Alerts {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.manage().window().maximize();
       /* //normal elert with ok button
        driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
        Thread.sleep(5000);
//        driver.switchTo().alert().accept();
        Alert myalert=driver.switchTo().alert();
        System.out.println(myalert.getText());
        myalert.accept();*/

     /*   //conformation alert
        driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
        Thread.sleep(2000);
//        driver.switchTo().alert().accept();
        Alert myalert=driver.switchTo().alert();
//        System.out.println(myalert.getText());
//        myalert.accept();
        myalert.dismiss();
        */

      /*  //Prompt alert
        driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
        Thread.sleep(3000);
//        driver.switchTo().alert().accept();
        Alert myalert=driver.switchTo().alert();
        myalert.sendKeys("welcome");
        myalert.accept();
        */

        //Handles alert without using SwitchTo().alert() by using explict wait
        driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
        Thread.sleep(3000);
        Alert myalert=mywait.until(ExpectedConditions.alertIsPresent());
        myalert.accept();
    }


}
