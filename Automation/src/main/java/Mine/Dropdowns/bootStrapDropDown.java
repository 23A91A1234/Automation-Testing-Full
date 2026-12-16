package Mine.Dropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class bootStrapDropDown {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.w3schools.com/bootstrap/bootstrap_dropdowns.asp?utm_source=chatgpt.com");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement dropdownele = driver.findElement(By.xpath("//button[@id='menu1']"));
        dropdownele.click();
        //select single option
        driver.findElement(By.xpath("//div[@class='dropdown open']//a[@role='menuitem'][normalize-space()='JavaScript']")).click();
        //capture all the options and find out the size



    }
}
