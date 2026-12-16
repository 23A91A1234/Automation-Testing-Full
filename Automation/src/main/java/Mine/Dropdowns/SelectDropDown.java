package Mine.Dropdowns;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

public class SelectDropDown {
    public static void main(String[] args)
    {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement dropdownele=driver.findElement(By.xpath("//select[@id='country']"));
        Select dropdown=new Select(dropdownele);
//        dropdown.selectByVisibleText("France");
//        dropdown.selectByValue("japan");
//        dropdown.selectByIndex(2);
        List<WebElement> options=dropdown.getOptions();
        System.out.println(options.size());
    }


}
