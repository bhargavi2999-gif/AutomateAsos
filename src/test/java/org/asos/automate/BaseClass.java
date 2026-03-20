package org.asos.automate;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

    public static WebDriver driver;

    public static void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);

        driver.get("https://www.asos.com/");
        
    }
    
    public static void takeScreenshot(String ss) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);

        File dest = new File("C:\\Users\\Jey soorya\\eclipse-workspace\\Asos\\src\\Screenshot" + ss + ".png");
        FileUtils.copyFile(src, dest);
    }
    
    public static void assertTrue(boolean condition, String msg) {
        if (condition) {
            System.out.println("PASS: " + msg);
        }
        else {
            System.out.println("FAIL: " + msg);
            throw new RuntimeException("Assertion Failed: " + msg);
        }
        }
        
       public static void pressEnter() throws AWTException {
    		Robot r =new Robot();
    		r.keyPress(KeyEvent.VK_ENTER);
    		r.keyRelease(KeyEvent.VK_ENTER);
        
    }
    public static void closeBrowser() {
        driver.quit();
    }
}
