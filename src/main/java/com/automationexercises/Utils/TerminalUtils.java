package com.automationexercises.Utils;

import com.automationexercises.Utils.logs.LogsManager;

public class TerminalUtils {
    public static void runCommand(String... commandParts) {
        try {

            Process process = Runtime.getRuntime().exec(commandParts);
            int exitCode = process.waitFor();
            if (exitCode != 0) {
                LogsManager.logError("Command failed with exit code: " + exitCode);
            }
        } catch (Exception e) {
            LogsManager.logError("Error executing command: " + String.join(" ", commandParts) + " - " + e.getMessage());
        }
    }
}
