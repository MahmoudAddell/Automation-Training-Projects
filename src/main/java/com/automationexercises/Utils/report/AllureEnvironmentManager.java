package com.automationexercises.Utils.report;

import com.automationexercises.Utils.logs.LogsManager;
import com.google.common.collect.ImmutableMap;

import java.io.File;

import static com.automationexercises.Utils.dataReader.PropertyReader.getProperty;
import static com.github.automatedowl.tools.AllureEnvironmentWriter.allureEnvironmentWriter;

public class AllureEnvironmentManager {
    public static void setEnvironmentVariables() {
        allureEnvironmentWriter(
                ImmutableMap.<String, String>builder()
                        .put("OS", getProperty("os.name"))
                        .put("Java version", getProperty("java.runtime.version"))
                        .put("Browser", getProperty("browserType"))
                        .put("Execution Type", getProperty("ExecutionType"))
                        .put("URL", getProperty("baseUrlWeb"))
                        .build(), String.valueOf(AllureConstants.RESULTS_FOLDER) + File.separator


        );
        LogsManager.logInfo("Allure environment variables have been set successfully.");
        AllureBinaryManager.downloadAndExtract();
    }
}
