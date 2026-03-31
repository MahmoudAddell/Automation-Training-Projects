package com.automationexercises.Utils.logs;

import com.automationexercises.Utils.report.AllureConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;

public class LogsManager {
    public static final String LOGS_PATH = AllureConstants.USER_DIR  + "/test-output/Logs/" ;

    private static Logger logger() {
        return LogManager.getLogger(Thread.currentThread().getStackTrace()[3].getClassName());

    }

    public static void logInfo(String... message) {
        logger().info(String.join(" ", message));
    }

    public static void logError(String... message) {
        logger().error(String.join(" ", message));
    }

    public static void logWarning(String... message) {
        logger().warn(String.join(" ", message));
    }

    public static void logDebug(String... message) {
        logger().debug(String.join(" ", message));
    }

    public static void logTrace(String... message) {
        logger().trace(String.join(" ", message));
    }

    public static void fatal(String... message) {
        logger().fatal(String.join(" ", message));
    }
}
