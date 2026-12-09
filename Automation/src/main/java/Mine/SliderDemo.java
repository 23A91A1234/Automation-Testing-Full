package Mine;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;

public class SliderDemo {
    public static void main(String[] args) {
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
        WebElement min_slider=driver.findElement(By.xpath("//div[@class='price-range-block']//span[1]"));
        min_slider.getLocation();
        min_slider.getLocation().getX();//59
        min_slider.getLocation().getY();//247
        System.out.println(min_slider.getLocation());
        Actions actions=new Actions(driver);
        actions.dragAndDropBy(min_slider,100,0).perform();//x willc hange to 158
        System.out.println(min_slider.getLocation());
        WebElement max_slider=driver.findElement(By.xpath("//div[@class='price-range-block']//span[2]"));
        System.out.println(max_slider.getLocation());
        actions.dragAndDropBy(max_slider,-200,0).perform();
        System.out.println(max_slider.getLocation());
    }
}
