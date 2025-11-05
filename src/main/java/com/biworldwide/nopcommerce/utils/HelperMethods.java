package com.biworldwide.nopcommerce.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HelperMethods {
    WebDriver driver;

    public HelperMethods(WebDriver driver){
        this.driver = driver;
    }

    public WebDriverWait wait(int seconds){
    return new WebDriverWait(driver, Duration.ofSeconds(seconds));}

    public WebElement waitForClick(WebElement ele){
        return  wait(20).until(ExpectedConditions.elementToBeClickable(ele));
    }

    public WebElement waitForVisible(WebElement ele){
        return  wait(20).until(ExpectedConditions.visibilityOf(ele));
    }

   public void enterData(By by, String data){
        driver.findElement(by).sendKeys(data);
    }
}
