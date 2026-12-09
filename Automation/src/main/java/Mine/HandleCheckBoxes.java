package Mine;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class HandleCheckBoxes {
    public static void main(String args[]) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        //1)select specific checkbox
//        driver.findElement(By.xpath("//label[@for='sunday']")).click();
        //2)to select multiple check boxes

        /*List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        for(WebElement ele : checkboxes)
        {
            ele.click();
        }
        for(int i=0;i<checkboxes.size();i++)
        {
            checkboxes.get(i).click();
        }*/

        /*//3) select last 3 checkboxes
        List<WebElement> checkboxes=driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        for(int i=checkboxes.size()-1;i>=checkboxes.size()-3;i--)
        {
            checkboxes.get(i).click();
        }*/

        /*//4)select first 3 checkboxes;
        List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        for (int i = 0; i < 3; i++) {
            checkboxes.get(i).click();
        }*/

       /* //5)unselect checkboxes if tey are selected
        List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
        for (int i = 0; i < 3; i++) {
            checkboxes.get(i).click();
        }
        Thread.sleep(5000);
        for (WebElement ele : checkboxes) {
            if(ele.isSelected()) ele.click();
        }*/

    }
}
