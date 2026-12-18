package Mine;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class FileUpload {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //single file upload
        Thread.sleep(5000);
        WebElement inputFile= driver.findElement(By.xpath("//input[@id='filesToUpload']"));
        inputFile.sendKeys("C:/Users/Dell/Documents/DSA_CLASSES/Bhavana_23A91A1234_resume.pdf");
        Thread.sleep(3000);
        if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("Bhavana_23A91A1234_resume.pdf"))
        {
            System.out.println("file is successfully uplaoded");
        }
        else System.out.println("Upload failed");

    }

}
