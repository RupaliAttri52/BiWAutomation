package com.biworldwide.nopcommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    WebDriver driver;

    By registerLink = By.cssSelector("a.ico-register");
    By loginLink    = By.cssSelector("a.ico-login");
    By shoppingCartLink = By.cssSelector("a.ico-cart");
    // Example product link (adjust as needed)
    By firstProductLink  = By.xpath("(//div[@class='product-item']//h2/a)[1]");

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

    public void selectFirstProduct() {
        //adding a featured product
        //scroll down until user see 'Feature product'
        WebDriverWait waitForPageLoad = new WebDriverWait(driver, Duration.ofSeconds(20));
        waitForPageLoad.until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        Actions actions = new Actions(driver);

        // Step 1: Hover on "Electronics" menu
        WebElement electronicsMenu = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[@href='/electronics' and text()='Electronics']")));
        wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//*[@href='/electronics' and text()='Electronics']"))));

        actions.moveToElement(electronicsMenu).pause(Duration.ofSeconds(2)).build().perform();

        // Step 2: Hover on "Camera & photo" subcategory
        WebElement cameraSubMenu = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[@href=\"/camera-photo\"]")));
        actions.moveToElement(cameraSubMenu).click().perform();

        WebElement appleICam = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='Apple iCam']")));
        appleICam.click();

        // Optional: Validate product page
        WebElement productTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='product-name']/h1")));
        System.out.println("Navigated to product: " + productTitle.getText());

//        driver.findElement(firstProductLink).click();
    }
}

