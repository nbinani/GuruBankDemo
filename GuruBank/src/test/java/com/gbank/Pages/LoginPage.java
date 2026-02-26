package com.gbank.Pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(name = "uid")
    WebElement username;

    @FindBy(name = "password")
    WebElement password;

    @FindBy(name = "btnLogin")
    WebElement loginBtn;

    public void login(String user, String pass) {
        username.sendKeys("mngr654829");
        password.sendKeys("yzyrudy");
        loginBtn.click();
    }
}



