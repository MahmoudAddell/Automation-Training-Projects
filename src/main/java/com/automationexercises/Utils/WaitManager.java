package com.automationexercises.Utils;

import com.automationexercises.Utils.dataReader.PropertyReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.FluentWait;

import java.time.Duration;
import java.util.ArrayList;

public class WaitManager {
   private final WebDriver driver;

    public WaitManager(WebDriver driver) {
         this.driver = driver;
    }

    public FluentWait<WebDriver> fluentWait() {
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(Long.parseLong(PropertyReader.getProperty("DEFAULT_WAIT"))))
                .pollingEvery(Duration.ofMillis(Long.parseLong(PropertyReader.getProperty("POLLING_INTERVAL_MILLIS"))))
                .ignoreAll(getexception());
    }
    private ArrayList<Class<? extends Exception>> getexception(){
        ArrayList<Class<? extends Exception>> exceptions = new ArrayList<>();
        exceptions.add(NoSuchElementException.class);
        exceptions.add(ElementClickInterceptedException.class);
        exceptions.add(ElementNotInteractableException.class);
        exceptions.add(StaleElementReferenceException.class);
        return exceptions;
    }
}
