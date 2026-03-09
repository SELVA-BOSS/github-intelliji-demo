package Day01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        //driver.findElement(By.id("datepicker")).sendKeys("27/02/2026");
        driver.findElement(By.xpath("//input[@id='start-date']")).sendKeys("03-02-2026");
        driver.findElement(By.xpath("//input[@id='end-date']")).sendKeys("27-02-2026");
        driver.findElement(By.xpath("//button[@class='submit-btn']")).click();
    }
}
