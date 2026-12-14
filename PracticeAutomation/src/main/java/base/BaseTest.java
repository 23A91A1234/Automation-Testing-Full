package base;

import org.jetbrains.annotations.TestOnly;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import java.time.Duration;

public class BaseTest {
    public WebDriver driver;

    @BeforeMethod(alwaysRun=true)
    public void setUp()
    {
        System.out.println("Browser initialization started");

        driver = new ChromeDriver();

        System.out.println("Browser initialized successfully");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://tutorialsninja.com/demo/");
    }
    @AfterMethod(alwaysRun=true)
    public void Dismiss()
    {

        if(driver!=null) driver.quit();
    }
}
