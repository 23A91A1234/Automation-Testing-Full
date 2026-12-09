package tests;

//import static org.testng.Assert.*;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import io.github.bonigarcia.wdm.WebDriverManager;
public class Day1Task3{
    @Test
    public void mani() throws InterruptedException{
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://maya.adityauniversity.in/");
        driver.findElement(By.xpath("//a[.='Login']")).click();
        Thread.sleep(3000);
        driver.findElement(By.name("roll_no")).sendKeys("manikanta",Keys.ENTER);
        Thread.sleep(3000);

        SoftAssert softAssert=new SoftAssert();
        //title
        String actualTitle=driver.getTitle();
        String expectedTitle="Sign In";
        softAssert.assertEquals(expectedTitle, actualTitle,"Title is mismatched");

        Thread.sleep(3000);
        //password
        String actualPass=driver.findElement(By.xpath("//input[@type='password']")).getAttribute("value");
        String expectedPass="";
        softAssert.assertEquals(actualPass, expectedPass,"Password is mismatched");
        Thread.sleep(3000);
        //border
        String actualMeaasge=driver.findElement(By.xpath("//p[.='Password is a required field']")).getText();
        String expectedMessage="Password is a required field";
        softAssert.assertEquals(actualMeaasge, expectedMessage,"Message is mismatched");


        Thread.sleep(5000);
        driver.quit();
        softAssert.assertAll();

    }


}