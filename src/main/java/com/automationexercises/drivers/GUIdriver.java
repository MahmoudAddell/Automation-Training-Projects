package com.automationexercises.drivers;

import com.automationexercises.Utils.actions.AlertActions;
import com.automationexercises.Utils.actions.BrowserActions;
import com.automationexercises.Utils.actions.ElementActions;
import com.automationexercises.Utils.actions.FrameActions;
import com.automationexercises.Utils.dataReader.PropertyReader;
import com.automationexercises.Utils.logs.LogsManager;
import com.automationexercises.validations.Validation;
import com.automationexercises.validations.Verification;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ThreadGuard;

public class GUIdriver {
 private final String browser = PropertyReader.getProperty("browserType");
    private  ThreadLocal<WebDriver> threadLocal = new  ThreadLocal<>();

public GUIdriver() {
    LogsManager.logInfo("Browser type from properties: "+ browser);
    Browser browsers = Browser.valueOf(browser.toUpperCase());
    LogsManager.logInfo("Initializing driver for browser: "+ browsers);
    AbstractDriver abstractDriver = browsers.getdirverfactory();
    WebDriver driver = ThreadGuard.protect(abstractDriver.createDriver()) ;
    threadLocal.set(driver);
}

public ElementActions element() {
    return new ElementActions(get());
}
public BrowserActions browser() {
    return new BrowserActions(get());
}
public AlertActions alert() {
    return new AlertActions(get());
}
public FrameActions frame() {
    return new FrameActions(get());
}
public Validation validation() {
    return new Validation(get());
}
public Verification verification() {
    return new Verification(get());
}

public  WebDriver get() {
    return threadLocal.get();
    }

    public  void quitdriver(){
        threadLocal.get().quit();
    }
}
