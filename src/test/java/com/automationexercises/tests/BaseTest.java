package com.automationexercises.tests;

import com.automationexercises.Utils.dataReader.JsonReader;
import com.automationexercises.drivers.GUIdriver;
import com.automationexercises.drivers.WebdriverProvider;
import org.openqa.selenium.WebDriver;

public class BaseTest implements WebdriverProvider {
    protected GUIdriver driver;
    protected JsonReader testdata;









    @Override
    public WebDriver getWebDriver() {
        return driver.get();
    }
}
