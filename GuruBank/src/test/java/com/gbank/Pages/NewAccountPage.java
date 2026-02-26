package com.gbank.Pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class NewAccountPage {

    WebDriver driver;

    public NewAccountPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "New Account")
    WebElement newAccount;

    @FindBy(name = "cusid")
    WebElement customerId;

    @FindBy(name = "inideposit")
    WebElement deposit;

    @FindBy(name = "button2")
    WebElement submit;

    public void createAccount(String custId) {

        newAccount.click();
        customerId.sendKeys(custId);
        deposit.sendKeys("5000");
        submit.click();
    }
}



