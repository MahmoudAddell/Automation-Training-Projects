package com.automationexercises.drivers;

import com.automationexercises.Utils.dataReader.PropertyReader;
import com.automationexercises.Utils.logs.LogsManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

public class EdgeFactory extends AbstractDriver {

    private static EdgeOptions getoptions(){
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--start-maximized");
        Map<String, Object> prefs = new HashMap<>();
        String userdir = System.getProperty("user.dir");
        String downloadPath = userdir + "\\src\\test\\resources\\downloads";
        prefs.put("profile.default_content_settings.popups", 0);
          prefs.put("download.prompt_for_download" , false);
          prefs.put("download.default_directory", downloadPath);
          options.setExperimentalOption("prefs", prefs);
          options.setUnhandledPromptBehaviour(UnexpectedAlertBehaviour.IGNORE);
          options.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true);
          options.setCapability(CapabilityType.UNHANDLED_PROMPT_BEHAVIOUR, UnexpectedAlertBehaviour.IGNORE);
          options.setCapability(CapabilityType.ENABLE_DOWNLOADS, true);

        options.addArguments("--disable-gpu");
        options.addArguments("--disable popup-blocking");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-info-bars");
       // options.addArguments("--disable-extensions");
        if (PropertyReader.getProperty("ExecutionType").equalsIgnoreCase("localHeadless")||
                PropertyReader.getProperty("ExecutionType").equalsIgnoreCase("Remote")){
            options.addArguments("--headless");
        }
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.setAcceptInsecureCerts(true);
        return options;

    }
    @Override
    public WebDriver createDriver() {
        if (PropertyReader.getProperty("ExecutionType").equalsIgnoreCase("local")||
       PropertyReader.getProperty("ExecutionType").equalsIgnoreCase("localHeadless") )
        {
         return new EdgeDriver(getoptions());
        } else if (PropertyReader.getProperty("ExcutionType").equalsIgnoreCase("Remote")) {
            try {
                return new RemoteWebDriver(
                        new URI("http://" + RemoteHost+":" + RemotePort +"/wd/hub").toURL(),getoptions()
                );
            } catch (Exception e) {
                LogsManager.logError("Failed to create RemoteWebDriver: " + e.getMessage());
                throw new RuntimeException("Failed to create RemoteWebDriver", e);
            }
        }
        else {
            LogsManager.logError("Invalid execution type: " + PropertyReader.getProperty("ExecutionType"));
            throw new IllegalArgumentException("Invalid execution type: " + PropertyReader.getProperty("ExecutionType"));
        }
    }
}
