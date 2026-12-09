package Day13Hovers;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;
import java.lang.Thread;
import java.io.File;
import java.nio.file.Files;

public class ScreenShot {

    public static void main(String[] args) throws InterruptedException, IOException {

        // Launch Browser
        WebDriver driver = new ChromeDriver();

        // Maximize Browser
        driver.manage().window().maximize();

        // Open Website
        driver.get("https://the-internet.herokuapp.com/");

        Thread.sleep(3000);

        // Capture Screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;

        File source = ts.getScreenshotAs(OutputType.FILE);

        // Destination Path
        File destination = new File(
                "C:\\Users\\6222\\Desktop\\mani\\google.png"
        );

        // Create Folder if Not Exists
        Files.createDirectories(destination.toPath().getParent());

        // Copy Screenshot
        Files.copy(source.toPath(), destination.toPath());

        System.out.println("Screenshot captured successfully!");

        // Close Browser
        driver.quit();
    }
}
