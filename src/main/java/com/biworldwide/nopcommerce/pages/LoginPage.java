package com.biworldwide.nopcommerce.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    By emailField    = By.id("Email");
    By pwdField      = By.id("Password");
    By loginBtn      = By.cssSelector("button.login-button");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String email, String pwd) {
        System.out.println("--email is: "+email);
        System.out.println("pwd is: "+pwd);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(pwdField).sendKeys(pwd);
        driver.findElement(loginBtn).click();
    }
}

