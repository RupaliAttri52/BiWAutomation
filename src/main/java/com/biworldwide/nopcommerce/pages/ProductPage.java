package com.biworldwide.nopcommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {
    WebDriver driver;

    //By addToCartBtn = By.id(""); // adjust ID as per product
    By cartNotification = By.cssSelector("p.content");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addToCart() {
        driver.findElement(By.cssSelector(".add-to-cart-button")).click();
        // optionally wait/validate the notification
    }
}

