package com.biworldwide.nopcommerce.stepDefinitions;

import com.biworldwide.nopcommerce.base.BaseClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import com.biworldwide.nopcommerce.pages.*;
import com.biworldwide.nopcommerce.utils.ConfigReader;
import com.biworldwide.nopcommerce.utils.ExtentReportManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class CheckoutSteps extends BaseClass {

    WebDriver driver;

    HomePage homePage;
    RegisterPage registerPage;
    LoginPage loginPage;
    ProductPage productPage;
    ShoppingCartPage cartPage;
    CheckoutPage checkoutPage;

    ExtentReports extent;
    ExtentTest test;

    // Store credentials
    static String email;
    String productName = "Apple iCam";

    private static final Logger logger = LogManager.getLogger(CheckoutSteps.class);


    // ---------------- Cucumber Hooks ----------------
    @Before
    public void setup() {
        driver = getDriver();
        extent = ExtentReportManager.getExtentReportInstance();
    }

    @After
    public void teardown(Scenario scenario) throws IOException {
        if (scenario.isFailed()) {
            // Capture screenshot
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            String screenshotPath = System.getProperty("user.dir") + "/target/screenshots/" + scenario.getName() + ".png";
            FileUtils.copyFile(src, new File(screenshotPath));
            test.fail("Scenario Failed").addScreenCaptureFromPath(screenshotPath);
        }
        extent.flush();
         tearDown(); // close browser
    }


    // ---------------- Scenario 1: Registration ----------------
    @Given("the user launches the nopCommerce website")
    public void launchWebsite() {
        logger.info("env is "+ ConfigReader.get("env"));
        setUp(ConfigReader.get("defaultBrowser"), ConfigReader.get("baseUrl"));
        driver = getDriver();
        homePage = new HomePage(driver);
        test = extent.createTest("Register New User Scenario");
        test.pass("Opened nopCommerce website");
        logger.info("test");
    }

    @When("the user completes the registration steps")
    public void completeRegistration() {
        registerPage = new RegisterPage(driver);
        homePage.clickRegister();

        // Generate unique email
        email = "user" + UUID.randomUUID().toString().substring(0, 5) + "@test.com";
        logger.info("email is: "+email);
        registerPage.registerUser("Rupali", "Attri", email, ConfigReader.get("defaultPassword"));
        test.pass("Completed registration with email: " + email);
    }

    @Then("a new account should be created successfully")
    public void verifyRegistration() throws InterruptedException {
        registerPage.verifyRegistrationSuccess();
        // Return to home Page
        registerPage.returnToHomePage();
        test.pass("Account created successfully");

    }

    // ---------------- Scenario 2: Product in Cart ----------------
    @Given("the user is a returning customer")
    public void returningCustomer() {
        homePage.clickLogin();
        loginPage = new LoginPage(driver);
        test = extent.createTest("Product Added to Cart Scenario");
        test.pass("Returning customer ready to login");
    }

    @When("the user logs in using newly created credentials")
    public void loginUser() {
        System.out.println("trying to login with email : "+email);
        loginPage.login(email, ConfigReader.get("defaultPassword"));
        test.pass("Logged in successfully");
    }

    @When("adds a product to the shopping cart")
    public void addProductToCart() {
        productPage = new ProductPage(driver);
        productPage.selectFirstProduct();
        productPage.addToCart();

        productName = "Apple iCam";
        test.pass("Product added to cart: " + productName);
    }

    @Then("validate the product is appearing in the cart")
    public void validateProductInCart() {
        cartPage = new ShoppingCartPage(driver);
        homePage.cartLink();
        cartPage.verifyProductInCart(productName);
        test.pass("Product validation in cart successful");
    }

    // ---------------- Scenario 3: Checkout ----------------
    @Given("the user has a product in the cart")
    public void productInCart() {
        //cart table exists when there is some items in the cart
        test = extent.createTest("Checkout Scenario");
        By checkoutItems = By.cssSelector("table.cart");
        Assert.assertTrue("Items are not added to the Cart",driver.findElement(checkoutItems).isDisplayed());
    }

    @When("the user proceeds to checkout and completes the checkout process")
    public void completeCheckout() {
        checkoutPage = new CheckoutPage(driver);
        cartPage.clickCheckout();
        test.pass("Checkout process completed");
    }

    @Then("user fills in the order details")
    public void verifyCheckoutSuccess() {
        checkoutPage.fillOrderDetails();
        checkoutPage.verifyCheckoutSuccessMessage();
        test.pass("Checkout completed successfully");
    }

    @Then("validate the order details should be displayed on the confirmation page")
    public void verifyOrderDetails() {
        checkoutPage.verifyOrderDetails();
        test.pass("Order details validated successfully");
    }
}
