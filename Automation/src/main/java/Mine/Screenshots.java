package Mine;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

public class Screenshots {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //full page screenshot
        TakesScreenshot ts= (TakesScreenshot) driver;
        File sourceFile=ts.getScreenshotAs(OutputType.FILE);
        File Destination=new File(System.getProperty("user.dir")+"\\src\\main\\java\\screenshots\\fullPage.png");
        sourceFile.renameTo(Destination);//copy source to destination

        //capture the screenshot of specific section
        WebElement block= driver.findElement(By.xpath("//div[@class='main']//div[@class='center clear']"));
        File sr=block.getScreenshotAs(OutputType.FILE);
        File dest=new File(System.getProperty("user.dir")+"\\src\\main\\java\\screenshots\\block.png");
        sr.renameTo(dest);
        //capture the screenshot of webelement
        WebElement ele= driver.findElement(By.xpath("//h1[contains(text(),'Demo:')]"));
        File src=ele.getScreenshotAs(OutputType.FILE);
        File dst=new File(System.getProperty("user.dir")+"\\src\\main\\java\\screenshots\\Webelement.png");
        src.renameTo(dst);

    }
}
