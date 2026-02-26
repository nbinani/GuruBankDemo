package com.gbank.Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class NewCustomerPage {

    WebDriver driver;

    public NewCustomerPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "New Customer")
    WebElement newCustomer;

    @FindBy(name = "name")
    WebElement custName;
    
    @FindBy(name= "dob")
    WebElement dofb;

    @FindBy(name = "addr")
    WebElement address;

    @FindBy(name = "city")
    WebElement city;

    @FindBy(name = "state")
    WebElement state;

    @FindBy(name = "pinno")
    WebElement pin;

    @FindBy(name = "telephoneno")
    WebElement phone;

    @FindBy(name = "emailid")
    WebElement email;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(name = "sub")
    WebElement submit;

    @FindBy(xpath="//td[text()='Customer ID']/following-sibling::td")
    WebElement customerId;

    public String createCustomer() throws InterruptedException {

        newCustomer.click();

        custName.sendKeys("Nisha");
        dofb.sendKeys("04/30/1983");
       Thread.sleep(1000);
        address.sendKeys("Pune");
        Thread.sleep(1000);
        city.sendKeys("Pune");
        Thread.sleep(1000);
        state.sendKeys("MH");
        Thread.sleep(1000);
        pin.sendKeys("400001");
        Thread.sleep(1000);
        phone.sendKeys("9876543210");
        Thread.sleep(1000);
        email.sendKeys("test"+System.currentTimeMillis()+"@mail.com");
        Thread.sleep(1000);
        password.sendKeys("pass123");
        Thread.sleep(1000);
        System.out.println("Filling customer form...");
        submit.click();
        System.out.println("Filling customer form...");

        return customerId.getText();
    }
}


