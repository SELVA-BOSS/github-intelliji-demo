package Day01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropMulti {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        WebElement colors = driver.findElement(By.id("colors"));
        Select select = new Select(colors);
        select.selectByVisibleText("Green");
        select.selectByVisibleText("Red");
        //if wanna select all use method selectall
    }
}
