package com.biworldwide.nopcommerce.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.PageFactory;

public class ShoppingCartPage {
    WebDriver driver;

    By productNameInCart = By.cssSelector("table.cart tbody tr td.product a");
    By checkoutBtn       = By.id("checkout");

    public ShoppingCartPage(WebDriver driver) {
        this.driver = driver;
        //PageFactory.initElements(driver,this);
    }

    public void verifyProductInCart(String expectedProductName) {
        String actualName = driver.findElement(productNameInCart).getText().trim();
        if (!actualName.equalsIgnoreCase(expectedProductName)) {
            throw new AssertionError("Expected product '" + expectedProductName + "' but found '" + actualName + "'");
        }
    }

    public void clickCheckout() {
        WebElement termsConditionsCheckbox = driver.findElement(By.id("termsofservice"));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", termsConditionsCheckbox);
        termsConditionsCheckbox.click();


        //click on checkout button
        WebElement checkoutButton = driver.findElement(By.id("checkout"));
        checkoutButton.click();
    }
}

