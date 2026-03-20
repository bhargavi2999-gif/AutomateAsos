package org.asos.automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class TestAsos extends BaseClass{

    public void runTests() throws Exception {

        setup();
        AsosElements  element = new AsosElements ();

        //HomePage
        String title = driver.getTitle();
        assertTrue(title.contains("ASOS"), "Homepage loaded");
        takeScreenshot("HomePage Verification");
        
        //Search
        element.searchBox.sendKeys("dress");
        pressEnter();
        Thread.sleep(3000);

        assertTrue(driver.getTitle().contains("dress"), "Search working");
        takeScreenshot("Search Verification");
        
        //Product Page
        element.product.click();
         Thread.sleep(3000);
        assertTrue(driver.getCurrentUrl().contains("prd"), "Product page opened");
        takeScreenshot("Product Verification");
        Thread.sleep(3000);
        
     // Add to Bag
        element = new AsosElements();
        WebElement sizeDropdown = driver.findElement(By.id("variantSelector"));
        Select dropDown = new Select(sizeDropdown);
        dropDown.selectByVisibleText("UK 8");
        Thread.sleep(2000);
        element.addToBag.click();
        Thread.sleep(5000);
        takeScreenshot("AddToBag With Size Selection");
        Thread.sleep(3000);
        assertTrue(driver.getTitle().contains("dress"), "Search working");
        System.out.println("Done Add to Bag");
        closeBrowser();
        
        //Login
        setup();
        element = new AsosElements();
        element.ClickIcon.click();
        Thread.sleep(2000);
        element.SignIn.click();
        Thread.sleep(7000);
        element = new AsosElements();
        element.email.click();
        element.email.sendKeys("testasosmvn@gmail.com");
        pressEnter();
        Thread.sleep(4000);
        element.password.click();
        element.password.sendKeys("Password@123");
        element.loginSubmit.click();
        Thread.sleep(5000);
        assertTrue(driver.getCurrentUrl().contains("asos"), "LoggedIN Successfully!");      
        takeScreenshot("Login Verification: My Profile");
        closeBrowser();
      

    }
    
}
