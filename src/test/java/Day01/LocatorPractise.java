package Day01;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LocatorPractise {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.id("name")).sendKeys("selva");
        driver.findElement(By.cssSelector("input#email")).sendKeys("pselva.0092@gmail.com");
        //css => tagname#idvalue
        driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("9677553784");
        //xpath=> //tagname[@id or name ='value']
        driver.findElement(By.xpath("//textarea[@id='textarea']")).sendKeys("335A periyar nagarpadalur");
        driver.findElement(By.xpath("//*[@id=\"male\"]")).click();
        driver.findElement(By.id("monday")).click();
        driver.findElement(By.id("wednesday")).click();
        //
       Select dropdown = new Select(driver.findElement(By.id("country")));


    }
}

