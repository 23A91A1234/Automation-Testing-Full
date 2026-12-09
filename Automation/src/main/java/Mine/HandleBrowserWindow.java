package Mine;
import java.util.*;
import com.sun.source.doctree.SeeTree;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class HandleBrowserWindow {
    public static void main(String[] args) throws InterruptedException
    {
        WebDriver driver=new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[2]/p[2]/a")).click();
        Set<String> windowIDs=driver.getWindowHandles();
        //Approach 1
//        List<String> windowList=new ArrayList(windowIDs);
//        String parent=windowList.get(0);
//        String child=windowList.get(1);
//        System.out.println(driver.getTitle());
//        //switch to child window
//        driver.switchTo().window(child);
//        System.out.println(driver.getTitle());
//        //switch to parent
//        driver.switchTo().window(parent);
        //Approach 2
        for(String winId : windowIDs)
        {
            String title=driver.switchTo().window(winId).getTitle();
            if(title.equals("OrangeHRM"))
            {
                driver.close(); //for closing specific window
                System.out.println(driver.getCurrentUrl());
            }
        }
    }
}
