package com.biworldwide.nopcommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.By.id;

public class RegisterPage {
    WebDriver driver;

    By genderFemale=By.id("gender-female");
    By firstName = id("FirstName");
    By lastName = id("LastName");
    By emailField = id("Email");
    By passwordField = id("Password");
    By confirmPassword = id("ConfirmPassword");
    By registerButton = id("register-button");
    By successMessage = By.className("result");
//    By continueButton= By.xpath("//a[text()='Continue']");
    By logOutLink= By.linkText("Log out");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void registerUser(String fName, String lName, String email, String pwd) {
        driver.findElement(genderFemale).click();
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(passwordField).sendKeys(pwd);
        driver.findElement(confirmPassword).sendKeys(pwd);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(registerButton).click();

    }

    public void verifyRegistrationSuccess() {
        String message = driver.findElement(successMessage).getText();
        if (!message.contains("Your registration completed")) {
            throw new AssertionError("Registration failed!");
        }
    }

    public void returnToHomePage() throws InterruptedException {
        WebElement continueBtn = driver.findElement(By.xpath("//a[text()='Continue']"));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30) );
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", continueBtn);

        //Thread.sleep(5000);
    //    driver.findElement(continueButton).click();
        driver.findElement(logOutLink).click();
        Thread.sleep(5000);
    }
}

