package com.automationexercises.listeners;

import com.automationexercises.FileUtils;
import com.automationexercises.Utils.TimeManager;
import com.automationexercises.Utils.dataReader.PropertyReader;
import com.automationexercises.Utils.logs.LogsManager;
import com.automationexercises.Utils.report.AllureAttachmentManager;
import com.automationexercises.Utils.report.AllureConstants;
import com.automationexercises.Utils.report.AllureEnvironmentManager;
import com.automationexercises.Utils.report.AllureReportGenerator;
import com.automationexercises.drivers.UITest;
import com.automationexercises.drivers.WebdriverProvider;
import com.automationexercises.media.ScreenshotManager;
import com.automationexercises.validations.Validation;
import org.openqa.selenium.WebDriver;
import org.testng.*;

import java.io.File;

public class TestNGListeners implements IExecutionListener, ITestListener, IInvokedMethodListener {

    public void onExecutionStart() {
        LogsManager.logInfo("Test execution started.");
        CleanTestOutputDirectory();
        LogsManager.logInfo("directory Clean finished.");
        CreateTestOutputDirectory();
        LogsManager.logInfo("directory Create finished.");
        PropertyReader.loadProperties();
        LogsManager.logInfo("properties loaded successfully.");
        AllureEnvironmentManager.setEnvironmentVariables();
        LogsManager.logInfo("Allure environment variables set successfully.");
    }


    public void onExecutionFinish() {
        AllureReportGenerator.generateReport(false);
        AllureReportGenerator.copyHistoryReport();
        AllureReportGenerator.generateReport(true);
        AllureReportGenerator.openReport(AllureReportGenerator.renameReport());
        LogsManager.logInfo("Test execution finished. Allure report generated and opened successfully.");
    }

    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            LogsManager.logInfo("Starting test: " + method.getTestMethod().getMethodName());
        }
    }

    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            Object testInstance = testResult.getInstance();
            if (testInstance.getClass().isAnnotationPresent(UITest.class)) {
                if (testInstance instanceof WebdriverProvider provider) {
                    WebDriver driver = provider.getWebDriver();
                    switch (testResult.getStatus()) {
                        case ITestResult.SUCCESS ->
                                ScreenshotManager.captureScreenShot(driver, "passed_" + testResult.getName());
                        case ITestResult.FAILURE ->
                                ScreenshotManager.captureScreenShot(driver, "failed_" + testResult.getName());
                        case ITestResult.SKIP ->
                                ScreenshotManager.captureScreenShot(driver, "Skipped_" + testResult.getName());
                    }
                }
            }
            Validation.assertAll(testResult);
            AllureAttachmentManager.attachLogs();
        }
    }



    public void onTestSuccess(ITestResult result) {

        LogsManager.logInfo("Test passed: " + result.getMethod().getMethodName());
    }


    public void onTestFailure(ITestResult result) {
        LogsManager.logInfo("Test failed: " + result.getMethod().getMethodName());
    }


    public void onTestSkipped(ITestResult result) {
        LogsManager.logInfo("Test skipped: " + result.getMethod().getMethodName());
    }

    private void CleanTestOutputDirectory(){
        FileUtils.cleanDirectory(AllureConstants.RESULTS_FOLDER.toFile());
        FileUtils.cleanDirectory(new File(ScreenshotManager.SCREENSHOT_DIR));
        FileUtils.cleanDirectory(new File("src/test/resources/downloads/"));
        FileUtils.ForceDeleteDirectory(new File(LogsManager.LOGS_PATH + File.separator + "logs.log"));

    }

    private void CreateTestOutputDirectory(){

        FileUtils.createDirectory(ScreenshotManager.SCREENSHOT_DIR);
        FileUtils.createDirectory("src/test/resources/downloads/");
    }
}
