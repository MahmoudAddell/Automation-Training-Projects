package com.automationexercises.drivers;

import com.automationexercises.Utils.dataReader.PropertyReader;
import org.openqa.selenium.WebDriver;

public abstract class AbstractDriver {
    protected final String RemoteHost = PropertyReader.getProperty("RemoteHost");
    protected final String RemotePort = PropertyReader.getProperty("RemotePort");
    protected String downloadPath = System.getProperty("user.dir") + "\\src\\test\\resources\\downloads";
    public abstract WebDriver createDriver();
}
