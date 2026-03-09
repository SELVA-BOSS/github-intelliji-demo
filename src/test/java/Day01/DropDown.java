package Day01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        //country - single select dropdown
        // one value to be selected
        // first save tat element (entire list) -> webelement
        WebElement country = driver.findElement(By.xpath("//*[@id=\"country\"]"));
        //create a object with select class
        Select select = new Select(country);
        //next use method to cal element
        select.selectByVisibleText("India");
    }
}
