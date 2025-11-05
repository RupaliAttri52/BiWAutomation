package com.biworldwide.nopcommerce.base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;


public class BaseClass {

    public static WebDriver driver;

    //Initialize WebDriver and open the website
    public void setUp() {
        // Setup ChromeDriver
    //    WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Maximize window and open website
        driver.manage().window().maximize();

        driver.get("https://demo.nopcommerce.com/");
    }

    //Close the browser and quit WebDriver
    public void tearDown() {
        if (driver != null) {
            driver.quit();

        }
    }

    //Getter for driver
    public WebDriver getDriver() {
        return driver;
    }
}
