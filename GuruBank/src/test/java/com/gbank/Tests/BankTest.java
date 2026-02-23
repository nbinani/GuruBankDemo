package com.gbank.Tests;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.gbank.Base.BaseClass;
import com.gbank.Pages.LoginPage;
import com.gbank.Pages.NewAccountPage;
import com.gbank.Pages.NewCustomerPage;

public class BankTest extends BaseClass {

    LoginPage login;
    NewCustomerPage customer;
    NewAccountPage account;

    @BeforeMethod
    public void pageSetup() {

        // 🔥 Initialize page objects with driver
        login = new LoginPage(driver);
        customer = new NewCustomerPage(driver);
        account = new NewAccountPage(driver);
    }

    @Test
    public void completeBankFlow() throws InterruptedException {

        login.login(
                prop.getProperty("username"),
                prop.getProperty("password"));
        System.out.println("Current URL: " + driver.getCurrentUrl());
        String custId = customer.createCustomer();

        account.createAccount(custId);
    }
}