package com.automationexercises.Utils.report;

import com.automationexercises.Utils.OsUtils;
import com.automationexercises.Utils.TerminalUtils;
import com.automationexercises.Utils.TimeManager;
import com.automationexercises.Utils.logs.LogsManager;
import org.apache.commons.io.FileUtils;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static com.automationexercises.Utils.dataReader.PropertyReader.getProperty;

public class AllureReportGenerator {

    public static void generateReport(boolean issinglefile) {
        Path outputDir = issinglefile ? AllureConstants.REPORT_PATH : AllureConstants.FULL_REPORT_PATH;
        List<String> command = new ArrayList<> ( List.of (
                AllureBinaryManager.getExecutable().toString(),
                "generate",
                AllureConstants.RESULTS_FOLDER.toString(),
                "-o",
                outputDir.toString(),
                "--clean"
        ));
        if (issinglefile) command.add("--single-file");
        TerminalUtils.runCommand(command.toArray(new String[0]));


    }

    public static void openReport(String ReportFileName) {
        if (!getProperty("ExecutionType").toLowerCase().contains("local"))
            return;

        Path reportPath = AllureConstants.REPORT_PATH.resolve(ReportFileName);
        switch (OsUtils.getOperatingSystem()) {
            case WINDOWS ->
                    TerminalUtils.runCommand("cmd.exe", "/c", "start", "\"\"", reportPath.toString());

            case MAC , LINUX ->
                TerminalUtils.runCommand("open", reportPath.toString());

            default -> LogsManager.logWarning("Unsupported operating system for opening Allure report: ");
        }
    }

    public static void copyHistoryReport() {
        try {
            FileUtils.copyDirectory(AllureConstants.HISTORY_FOLDER.toFile(), AllureConstants.RESULTS_HISTORY_FOLDER.toFile());

        }catch ( Exception e){
            LogsManager.logError("Failed to copy history folder: " + e.getMessage());
        }
    }

    public static String renameReport(){
        String newfileName = AllureConstants.REPORT_PREFIX + TimeManager.getTimeStamp() + AllureConstants.REPORT_EXTENSION;
        com.automationexercises.FileUtils.renameDirectory(AllureConstants.REPORT_PATH.resolve(AllureConstants.INDEX_HTML).toString(), newfileName);
        return newfileName;
    }
}
