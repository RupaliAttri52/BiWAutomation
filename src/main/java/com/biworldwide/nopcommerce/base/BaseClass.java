package com.biworldwide.nopcommerce.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import java.time.Duration;

public class BaseClass {

    public static WebDriver driver;

    //Initialize WebDriver and open the website
    public void setUp(String browser, String url) {
        // Setup ChromeDriver
        //    WebDriverManager.chromedriver().setup();
        switch (browser) {
            case "chrome":
                driver = new ChromeDriver();
                break;

            case "fireFox":
                System.setProperty("webDriver.gecko.driver", "path");
                driver = new FirefoxDriver();


        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Maximize window and open website
        driver.manage().window().maximize();

        driver.get(url);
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
