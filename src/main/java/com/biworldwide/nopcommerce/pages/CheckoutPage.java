package com.biworldwide.nopcommerce.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {
    WebDriver driver;


    By billingContinueBtn = By.cssSelector("button.new-address-next-step-button");
    By shippingContinueBtn= By.cssSelector("button.shipping-method-next-step-button");
    By paymentContinueBtn = By.cssSelector("button.payment-method-next-step-button");
    By confirmOrderBtn    = By.cssSelector("button.confirm-order-next-step-button");
    By orderSuccessMsg    = By.cssSelector("div.section.order-completed div.title");
    By orderNumberText    = By.cssSelector("div.order-number strong");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void checkoutAsRegisteredUser() {
        driver.findElement(billingContinueBtn).click();
        driver.findElement(shippingContinueBtn).click();
        driver.findElement(paymentContinueBtn).click();
        driver.findElement(confirmOrderBtn).click();
    }

    public void verifyCheckoutSuccessMessage() {
        boolean msg=driver.findElement(By.xpath("//h2[text()='Your order has been successfully processed!']")).isDisplayed();
        if (msg) {
            System.out.println("Order success message is displayed: " + driver.findElement(By.xpath("//h2[text()='Your order has been successfully processed!']")).getText());
        }
    }

    public void verifyOrderDetails() {
        String orderNo = driver.findElement(orderNumberText).getText();
        if (orderNo == null || orderNo.isEmpty()) {
            throw new AssertionError("Order number not found in order details");
        }
        System.out.println("Order placed. Order number: " + orderNo);
    }

    public void fillOrderDetails() {
        //verify details auto-updated
        String firstName=driver.findElement(By.xpath("//label[@for=\"BillingNewAddress_FirstName\"]/following-sibling::input")).getAttribute("value");
        System.out.println("FirstName is: "+firstName);


        String lastName=driver.findElement(By.xpath("//label[@for=\"BillingNewAddress_LastName\"]/following-sibling::input")).getAttribute("value");
        System.out.println("Lastname is: "+lastName);

        String email = driver.findElement(By.xpath("//label[@for=\"BillingNewAddress_Email\"]/following-sibling::input")).getAttribute("value");
        System.out.println("email is: "+email);

        //Select state from drop down
        Select select = new Select(driver.findElement(By.id("BillingNewAddress_StateProvinceId")));
        select.selectByVisibleText("California");


        //input default address details
        driver.findElement(By.xpath("//label[@for=\"BillingNewAddress_City\"]/following-sibling::input")).sendKeys("City");

        driver.findElement(By.xpath("//label[@for=\"BillingNewAddress_Address1\"]/following-sibling::input")).sendKeys("Address1");

        driver.findElement(By.xpath("//label[@for=\"BillingNewAddress_ZipPostalCode\"]/following-sibling::input")).sendKeys("MK6");

        driver.findElement(By.xpath("//label[@for=\"BillingNewAddress_PhoneNumber\"]/following-sibling::input")).sendKeys("1234567890");

        //click cont. button

        driver.findElement(By.xpath("//*[@class='button-1 new-address-next-step-button']")).click();
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement shippingMethod=driver.findElement(By.xpath("//input[@value='Ground___Shipping.FixedByWeightByTotal']"));

        wait.until(ExpectedConditions.elementToBeClickable(shippingMethod));

        // on shipping address
        shippingMethod.click();



// click on continue button
        WebElement continueShippingBtn=driver.findElement(By.xpath("//button[@class='button-1 shipping-method-next-step-button']"));
        wait.until(ExpectedConditions.elementToBeClickable(continueShippingBtn));
        continueShippingBtn.click();


        // click on payment method
        driver.findElement(By.xpath("//*[@value='Payments.CheckMoneyOrder']")).click();

        // click on continue
        driver.findElement(By.xpath("//*[@class='button-1 payment-method-next-step-button']")).click();

        //click on continue of payment information
        driver.findElement(By.xpath("//button[@class='button-1 payment-info-next-step-button']")).click();

        // click on confirm order
        driver.findElement(By.xpath("//*[@class='button-1 confirm-order-next-step-button']")).click();

        }
}

