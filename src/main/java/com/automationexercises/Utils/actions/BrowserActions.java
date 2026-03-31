package com.automationexercises.Utils.actions;

import com.automationexercises.Utils.logs.LogsManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;

public class BrowserActions {
  private final   WebDriver driver;

    public BrowserActions(WebDriver driver) {
        this.driver = driver;  }


    public void navigateTo(String url){
        driver.get(url);
            LogsManager.logInfo("Navigating to: " + url);
    }

    public void refreshPage(){
        driver.navigate().refresh();
    }

    public void CloseCurrentWindow(){
        driver.close();
    }

    public String getCurrentUrl(){
       String url = driver.getCurrentUrl();
        LogsManager.logInfo("Current URL: " + url);
       return url;
    }

    public void maximizeWindow(){
        driver.manage().window().maximize();
    }

    public void OpenNewWindow(){
        driver.switchTo().newWindow(WindowType.WINDOW);
    }

    public void closeExtensionTab() {
        if (driver.getWindowHandles().size() > 1) {
            String originalWindow = driver.getWindowHandle();
            for (String handle : driver.getWindowHandles()) {
                if (!handle.equals(originalWindow)) {
                    driver.switchTo().window(handle);
                    driver.close();
                    break;
                }
            }
            driver.switchTo().window(originalWindow);
            LogsManager.logInfo("Extension tab closed.");
        }
    }
}
