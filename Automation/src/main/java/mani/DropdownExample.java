//package mani;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.Select;
//
//public class DropdownExample {
//
//    public static void main(String[] args) throws InterruptedException {
//
//        WebDriver driver = new ChromeDriver();
//
//        driver.manage().window().maximize();
//
//        // Open website
//        driver.get("https://the-internet.herokuapp.com/");
//
//        Thread.sleep(3000);
//
//        // Click Dropdown link
//        driver.findElement(
//                By.xpath("//a[.='Dropdown']")
//        ).click();
//
//        Thread.sleep(3000);
//
//        // Create Select object
//        Select course = new Select(
//                driver.findElement(By.xpath("//select[@id='dropdown']"))
//        );
//
//        // Select by visible text
//        course.selectByVisibleText("Option 1");
//
//        Thread.sleep(2000);
//
//        // Select by value
//        course.selectByValue("2");
//
//        Thread.sleep(2000);
//
//        // Select by index
//        course.selectByIndex(1);
//
//        Thread.sleep(2000);
//
//        driver.quit();
//    }
//}