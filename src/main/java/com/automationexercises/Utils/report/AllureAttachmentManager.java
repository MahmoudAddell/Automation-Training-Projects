package com.automationexercises.Utils.report;

import com.automationexercises.Utils.TimeManager;
import com.automationexercises.Utils.logs.LogsManager;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.LoggerContext;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;

public class AllureAttachmentManager {
    public static void attachScreenShot(String name ,String path) {
      try {
          Path screenshotPath = Path.of(path);
          if (Files.exists(screenshotPath)) {
              Allure.addAttachment(name, Files.newInputStream(screenshotPath));
          }else {
              LogsManager.logError("Screenshot not found" + path);
          }
      }catch (Exception e){
          LogsManager.logError("error attaching ScreenShot" + e.getMessage());
      }
    }


    public static void attachLogs(){
       try {
           LogManager.shutdown();
           File logFile = new File(LogsManager.LOGS_PATH +"logs.log");
           ((LoggerContext) LogManager.getContext(false)).reconfigure();
           if (logFile.exists()) {
               Allure.attachment("logs.log", Files.readString(logFile.toPath()));
           }

       } catch (Exception e) {
       LogsManager.logError("error attaching Logs" + e.getMessage());

       }

    }
}
