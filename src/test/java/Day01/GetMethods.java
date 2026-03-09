package Day01;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class GetMethods {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        Thread.sleep(3000);

        //gettitle
        //String title = driver.getTitle();
        //System.out.println(title);

        //getpagesource
        //String source = driver.getPageSource();
        //System.out.println(source);

        //getcurrenturl
       // String current = driver.getCurrentUrl();
        //System.out.println(current);

        //getwindowhandle
        //String windowid = driver.getWindowHandle();
        //System.out.println(windowid);

        //getwindowhandles
        Set<String> winhandles = driver.getWindowHandles();
        System.out.println(winhandles);
    }
}
