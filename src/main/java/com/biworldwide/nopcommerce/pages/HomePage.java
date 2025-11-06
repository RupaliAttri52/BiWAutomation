package com.biworldwide.nopcommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    WebDriver driver;

    By registerLink = By.cssSelector("a.ico-register");
    By loginLink    = By.cssSelector("a.ico-login");
    By shoppingCartLink = By.cssSelector("a.ico-cart");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickRegister() {
        driver.findElement(registerLink).click();
    }

    public void clickLogin() {
        driver.findElement(loginLink).click();
    }

    public void cartLink() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(shoppingCartLink));
        driver.findElement(shoppingCartLink).click();
    }

}

