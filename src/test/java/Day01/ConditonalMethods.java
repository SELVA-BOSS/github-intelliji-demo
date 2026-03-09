package Day01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConditonalMethods {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        Thread.sleep(2000);
        //ConditonalMethods will return boolen values only
        //find the locator and save the element
        // WebElement fname = driver.findElement(By.name("fname"));
        //   boolean status = fname.isEnabled();
        // demo
    }
}
