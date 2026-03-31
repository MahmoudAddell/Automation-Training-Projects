package com.automationexercises.media;

import com.automationexercises.Utils.TimeManager;
import com.automationexercises.Utils.logs.LogsManager;
import com.automationexercises.Utils.report.AllureAttachmentManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class ScreenshotManager {
    public static final String SCREENSHOT_DIR = "test-output/screenshots/";

    /**
     * Captures a screenshot of the current browser window and saves it to the specified directory with a timestamp.

     */
    public static void captureScreenShot( WebDriver driver ,String screenShotName) {
            try {
                // Capture the screenshot using Selenium WebDriver
                // (Assuming you have a WebDriver instance named 'driver')
                 File screenshotSrc = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                 File screenshotPath = new File(SCREENSHOT_DIR + screenShotName + TimeManager.getTimeStamp() + ".png");
                 FileUtils.copyFile(screenshotSrc, screenshotPath);


                AllureAttachmentManager.attachScreenShot(screenShotName, screenshotPath.getPath());

                LogsManager.logInfo("Screenshot captured: " + screenshotPath.getPath());
            } catch (Exception e) {
            LogsManager.logError("Screenshot capture failed: " + e.getMessage());
            }
        }

        /**
         * Captures a screenshot of a specific web element identified by the provided locator and saves it to the specified directory with a timestamp.

         */
        public static void captureElementScreenShot(String screenShotName, WebDriver driver, By element) {
            try {
                File screenshotFile =  driver.findElement(element).getScreenshotAs(OutputType.FILE);
                String ariaLabel = driver.findElement(element).getAccessibleName();
                File screenshotPath = new File(SCREENSHOT_DIR + ariaLabel + TimeManager.getTimeStamp() + ".png");
                FileUtils.copyFile(screenshotFile, screenshotPath);

                //TODO: attach element screenshot to allure report

                LogsManager.logInfo("Element screenshot captured: " + screenshotPath.getPath());
            } catch (Exception e) {
                LogsManager.logError("Element screenshot capture failed: " + e.getMessage());
            }
        }
}
