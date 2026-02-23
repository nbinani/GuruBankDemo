package com.gbank.Base;


import java.io.InputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.gbank.factory.DriverFactory;

public class BaseClass {

    protected WebDriver driver;
    protected Properties prop;

    @BeforeMethod
    public void setUp() throws Exception {

        // 1️⃣ Initialize Properties object
        prop = new Properties();

        // 2️⃣ Load config file from resources
        InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream("Config/config.properties");

        if (input == null) {
            throw new RuntimeException("Config file not found in resources folder!");
        }

        prop.load(input);

        // 3️⃣ Initialize WebDriver
        String browser = prop.getProperty("browser");
        driver = DriverFactory.initDriver(browser);

        if (driver == null) {
            throw new RuntimeException("Driver initialization failed. Check browser value in config.properties");
        }

        // 4️⃣ Open application URL
        driver.get(prop.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
